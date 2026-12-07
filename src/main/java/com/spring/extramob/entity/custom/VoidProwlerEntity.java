package com.spring.extramob.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class VoidProwlerEntity extends Monster {
    //Idle Animation
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public final AnimationState poseAnimationState = new AnimationState();
    private int poseAnimationTimeout = 0;

    private int poseStartTick = 0;

    private static final Identifier SPEED_MODIFIER_ATTACKING_ID = Identifier.withDefaultNamespace("attacking");
    private static final AttributeModifier SPEED_MODIFIER_ATTACKING = new AttributeModifier(
            SPEED_MODIFIER_ATTACKING_ID, (-55.0F), AttributeModifier.Operation.ADD_VALUE
    );

    private static final EntityDataAccessor<Boolean> DATA_POSING= SynchedEntityData.defineId(VoidProwlerEntity.class, EntityDataSerializers.BOOLEAN);
    private boolean isPosing = false;

    public VoidProwlerEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, (double) 1.0F, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, (double) 1.0F, 0.0F));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 20.0F));

        this.targetSelector.addGoal(0,new VoidProwlerNearestTargetGoal(this,Player.class,true));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Endermite.class, true, false));
    }


    //attribute
    public static AttributeSupplier.Builder createVoidProwlerAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, (double) 60.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.13F)
                .add(Attributes.FOLLOW_RANGE, 80.0F)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.STEP_HEIGHT, 1.0);
    }

    //anim
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }

        if (!this.level().isClientSide()) {
            AttributeInstance movementSpeed = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if (this.isPosing){
                if (this.poseStartTick == 0){
                    this.poseStartTick = this.tickCount;
                    movementSpeed.addTransientModifier(SPEED_MODIFIER_ATTACKING);

                }
                if (this.tickCount - this.poseStartTick >= 20){
                    this.entityData.set(DATA_POSING,false);
                    this.poseStartTick = 0;
                    movementSpeed.removeModifier(SPEED_MODIFIER_ATTACKING_ID);

                }
            }
        }

    }

    private void setupAnimationStates() {
        if (this.isPosing) {
            if(this.poseAnimationTimeout == 0) {
                this.poseAnimationTimeout = 20;
                this.poseAnimationState.start(this.tickCount);
            }else if(this.poseAnimationTimeout - 1 <= 0){
                this.poseAnimationTimeout = 0;
            }else {
               this.poseAnimationTimeout --;
            }
        }else {
            this.poseAnimationState.stop();
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = 20;
                this.idleAnimationState.start(this.tickCount);
            } else {
                this.idleAnimationTimeout--;
            }
        }
    }

    private boolean poseBool(){
        isPosing = this.entityData.get(DATA_POSING);
        return isPosing;
    }

    //hurt
    private boolean hurtWithCleanWater(ServerLevel level, DamageSource source, AbstractThrownPotion thrownPotion, float damage) {
        ItemStack potionItemStack = thrownPotion.getItem();
        PotionContents potionContents = potionItemStack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
        return potionContents.is(Potions.WATER) ? super.hurtServer(level, source, damage) : false;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        if (this.isInvulnerableTo(level, source)) {
            return false;
        } else {
            AbstractThrownPotion thrownPotion = source.getDirectEntity() instanceof AbstractThrownPotion potion ? potion : null;
            if (!source.is(DamageTypeTags.IS_PROJECTILE) && thrownPotion == null) {
                boolean result = super.hurtServer(level, source, damage);
                if (!(source.getEntity() instanceof LivingEntity) && this.random.nextInt(10) != 0) {
                    teleport();
                }
                return result;
            } else {
                boolean hurtWithCleanWater = thrownPotion != null && this.hurtWithCleanWater(level, source, thrownPotion, damage);

                for (int i = 0; i < 64; i++) {
                    if (this.teleport()) {
                        return true;
                    }
                }

                return hurtWithCleanWater;
            }
        }
    }

    @Override
    public boolean isSensitiveToWater() {
        return true;
    }

    //tp
    protected boolean teleport() {
        if (!this.level().isClientSide() && this.isAlive()) {
            double xx = this.getX() + (this.random.nextDouble() - 0.5) * 64.0;
            double yy = this.getY() + (this.random.nextInt(64) - 32);
            double zz = this.getZ() + (this.random.nextDouble() - 0.5) * 64.0;
            return this.teleport(xx, yy, zz);
        } else {
            return false;
        }
    }

    private boolean teleport(double x, double y, double z) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(x, y, z);

        while (pos.getY() > this.level().getMinY() && !this.level().getBlockState(pos).blocksMotion()) {
            pos.move(Direction.DOWN);
        }

        BlockState blockState = this.level().getBlockState(pos);
        boolean couldStandOn = blockState.blocksMotion();
        boolean isWet = blockState.getFluidState().is(FluidTags.WATER);
        if (couldStandOn && !isWet) {
            Vec3 oldPos = this.position();
            boolean result = this.randomTeleport(x, y, z, true);
            if (result) {
                this.level().gameEvent(GameEvent.TELEPORT, oldPos, GameEvent.Context.of(this));
                if (!this.isSilent()) {
                    this.level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.ENDERMAN_TELEPORT, this.getSoundSource(), 1.0F, 1.0F);
                    this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                }
            }

            return result;
        } else {
            return false;
        }
    }

    private boolean teleportTowardsEntity(Entity entity) {
        Vec3 dir = new Vec3(this.getX() - entity.getX(),this.getY() - entity.getY(),this.getZ() - entity.getZ());
        dir = dir.normalize();

        if (this.distanceTo(entity) > 8) {
            float distToTravel = this.distanceTo(entity) / 2;

            double posX = this.getX() - dir.x * distToTravel;
            double posY = this.getY() +(this.random.nextInt(16)) - dir.y * distToTravel;
            double posZ = this.getZ() - dir.z * distToTravel;

            this.entityData.set(DATA_POSING,true);

            return this.teleport(posX, posY, posZ);
        }else {
            this.entityData.set(DATA_POSING,true);
            return this.teleport(entity.getX(), entity.getY(), entity.getZ());
        }
    }

    //custom goal
    private static class VoidProwlerNearestTargetGoal extends NearestAttackableTargetGoal<Player> {
        private final VoidProwlerEntity voidProwler;
        private int teleportTime;

        public VoidProwlerNearestTargetGoal(VoidProwlerEntity voidProwler, Class<Player> targetType, boolean mustSee) {
            super(voidProwler, targetType, mustSee);
            this.voidProwler = voidProwler;

        }

        @Override
        public void start() {
            this.teleportTime = 0;
            super.start();
        }

        @Override
        public void tick() {
            if (this.voidProwler.getTarget() == null) {
                super.setTarget(null);
            } else {
                if (this.target != null && !this.voidProwler.isPassenger()) {
                    if (this.target.distanceToSqr(this.voidProwler) > 8
                            && this.teleportTime++ >= this.adjustedTickDelay(60)
                            && this.voidProwler.teleportTowardsEntity(this.target)) {
                        this.teleportTime = 0;
                    }
                }

                super.tick();
            }
        }
    }

    //data

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(DATA_POSING, false);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if(DATA_POSING.equals(accessor) ){
            this.poseBool();
        }
        super.onSyncedDataUpdated(accessor);

    }

    //sound

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENDERMAN_HURT;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.ENDERMAN_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDERMAN_DEATH;
    }
}