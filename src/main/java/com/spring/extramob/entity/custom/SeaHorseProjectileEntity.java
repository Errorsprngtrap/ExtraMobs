package com.spring.extramob.entity.custom;

import com.spring.extramob.entity.ModEntities;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class SeaHorseProjectileEntity extends Projectile {
    public SeaHorseProjectileEntity(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    public SeaHorseProjectileEntity(Level level, SeahorseEntity owner) {
        this(, level);
        this.setOwner(owner);
        this.setPos(
                owner.getX() - (owner.getBbWidth() + 1.0F) * 0.5 * Mth.sin(owner.yBodyRot * (float) (Math.PI / 180.0)),
                owner.getEyeY() - 0.1F,
                owner.getZ() + (owner.getBbWidth() + 1.0F) * 0.5 * Mth.cos(owner.yBodyRot * (float) (Math.PI / 180.0))
        );
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {

    }
}
