/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.goal.FloatGoal
 *  net.minecraft.world.entity.ai.goal.Goal
 *  net.minecraft.world.level.Level
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData.DataValue
 *  net.minecraft.network.syncher.SynchedEntityData.Builder
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 */
package net.donila.friend.face;

import java.util.List;
import net.donila.friend.face.Eyes;
import net.donila.friend.face.Faced;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class Peeper
extends PathfinderMob
implements Faced {
    private static final EntityDataAccessor<CompoundTag> FACE = SynchedEntityData.defineId(Peeper.class, (EntityDataSerializer)EntityDataSerializers.COMPOUND_TAG);
    private final Eyes eyes = new Eyes((Mob)this, FACE);

    public Peeper(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setCustomName((Component)Component.literal((String)"Лупоглазыч"));
        this.setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    @Override
    public Eyes eyes() {
        return this.eyes;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FACE, Eyes.начало());
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, (Goal)new FloatGoal((Mob)this));
    }

    public void tick() {
        super.tick();
        this.eyes.tick();
    }

    public boolean hurt(DamageSource откуда, float сколько) {
        boolean больно = super.hurt(откуда, сколько);
        if (больно && !this.level().isClientSide) {
            this.eyes.ударили(откуда);
        }
        return больно;
    }

    public int getHeadRotSpeed() {
        return this.eyes.getHeadRotSpeed();
    }

    public int getMaxHeadYRot() {
        return this.eyes.getMaxHeadYRot();
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> ключ) {
        super.onSyncedDataUpdated(ключ);
        if (this.eyes == null) {
            return;
        }
        this.eyes.число(ключ);
    }

    public void onSyncedDataUpdated(List<SynchedEntityData.DataValue<?>> список) {
        super.onSyncedDataUpdated(список);
        if (this.eyes == null) {
            return;
        }
        this.eyes.числа(список);
    }

    public boolean isPushable() {
        return false;
    }
}

