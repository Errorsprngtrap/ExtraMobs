package com.spring.extramob.entity.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AgeableWaterCreature;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LlamaSpit;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class SeahorseEntity extends AgeableWaterCreature implements RangedAttackMob {
    //Idle Animation
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    private boolean shoot = false;
    private int shootTimer = 60;
    private int shootTimerStartTick = 0;


    public SeahorseEntity(EntityType<? extends AgeableWaterCreature> type, Level level) {
        super(type, level);
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);

    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new RandomSwimmingGoal(this, 1.0, 10));
        this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.targetSelector.addGoal(0, new AttackDrownedGoal(this));

    }

    //attribute
    public static AttributeSupplier.Builder createSeaHorseAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, (double) 20.0F);
    }

    //anim
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }

        if (!this.level().isClientSide()) {
            if (shoot){
                if (this.shootTimerStartTick == 0) {
                    this.shootTimerStartTick = this.tickCount;
                }
                if (this.tickCount - this.shootTimerStartTick >= shootTimer){
                    this.shoot = false;
                    this.shootTimerStartTick = 0;
                }
            }
        }

    }

    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0){
            this.idleAnimationTimeout = 20;
            this.idleAnimationState.start(this.tickCount);
        }else{
            this.idleAnimationTimeout--;
        }
    }


    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }


    private void spit(LivingEntity target) {
        SeaHorseProjectileEntity projectile = new SeaHorseProjectileEntity(this.level(), this);

        double xd = target.getX() - this.getX();
        double yd = target.getY(0.3333333333333333) - projectile.getY();
        double zd = target.getZ() - this.getZ();
        double yo = Math.sqrt(xd * xd + zd * zd) * 0.2F;
        if (this.level() instanceof ServerLevel serverLevel) {
           Projectile.spawnProjectileUsingShoot(projectile, serverLevel, ItemStack.EMPTY, xd, yd + yo, zd, 1.5F, 10.0F);
        }

        this.shoot = true;
//        LlamaSpit spit = new LlamaSpit(this.level(), this);
//        double xd = target.getX() - this.getX();
//        double yd = target.getY(0.3333333333333333) - spit.getY();
//        double zd = target.getZ() - this.getZ();
//        double yo = Math.sqrt(xd * xd + zd * zd) * 0.2F;
//        if (this.level() instanceof ServerLevel serverLevel) {
//            Projectile.spawnProjectileUsingShoot(spit, serverLevel, ItemStack.EMPTY, xd, yd + yo, zd, 1.5F, 10.0F);
//        }
//
//        if (!this.isSilent()) {
//            this.level()
//                    .playSound(
//                            null,
//                            this.getX(),
//                            this.getY(),
//                            this.getZ(),
//                            SoundEvents.LLAMA_SPIT,
//                            this.getSoundSource(),
//                            1.0F,
//                            1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F
//                    );
//        }
//
//        this.shoot = true;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        if (!shoot) {
            this.spit(target);
        }
    }

    private static class AttackDrownedGoal extends NearestAttackableTargetGoal<Drowned> {
        public AttackDrownedGoal(SeahorseEntity seahorseEntity) {
            super(seahorseEntity, Drowned.class,6,false,true,((target, level) -> target.isAlive()));
        }

        @Override
        protected double getFollowDistance() {
            return super.getFollowDistance() * 0.25;
        }
    }


}
