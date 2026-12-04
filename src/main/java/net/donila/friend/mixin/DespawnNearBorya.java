/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Mob
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package net.donila.friend.mixin;

import net.donila.friend.entity.ЗлыеВокругБори;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={Mob.class})
public abstract class DespawnNearBorya {
    @Redirect(method={"checkDespawn"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;distanceToSqr(Lnet/minecraft/world/entity/Entity;)D"))
    private double mcfriend$иДоБори(Entity игрок, Entity я) {
        return ЗлыеВокругБори.ближе(игрок.distanceToSqr(я), я.level(), я.getX(), я.getY(), я.getZ());
    }
}

