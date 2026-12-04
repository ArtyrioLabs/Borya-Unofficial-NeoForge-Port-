/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.goal.target.TargetGoal
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package net.donila.friend.mixin;

import net.donila.friend.task.Enemies;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TargetGoal.class})
public abstract class TargetGoalSwitch {
    @Shadow
    @Final
    protected Mob mob;
    @Unique
    private int mcfriend$проверял = -1073741824;

    @Inject(method={"canContinueToUse"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$кБлижнему(CallbackInfoReturnable<Boolean> info) {
        Enemies.Цель цель;
        TargetGoalSwitch targetGoalSwitch = this;
        if (!(targetGoalSwitch instanceof Enemies.Цель) || !(цель = (Enemies.Цель)((Object)targetGoalSwitch)).mcfriend$наИгрока() || this.mob.level().isClientSide || this.mob.tickCount - this.mcfriend$проверял < 10) {
            return;
        }
        this.mcfriend$проверял = this.mob.tickCount;
        LivingEntity сейчас = this.mob.getTarget();
        if (сейчас != null && Enemies.ближеДругой(this.mob, сейчас, цель.mcfriend$условия())) {
            info.setReturnValue(false);
        }
    }
}

