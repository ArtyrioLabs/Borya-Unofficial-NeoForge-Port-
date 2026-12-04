/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.world.level.biome.Biome.Precipitation
 *  net.minecraft.core.BlockPos
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package net.donila.friend.mixin;

import net.donila.friend.perception.Weather;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Biome.class})
public abstract class BiomeForced {
    @Inject(method={"hasPrecipitation"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$естьОсадки(CallbackInfoReturnable<Boolean> cir) {
        if (Weather.навязано != null) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method={"getPrecipitationAt"}, at={@At(value="HEAD")}, cancellable=true)
    private void mcfriend$какиеОсадки(BlockPos pos, CallbackInfoReturnable<Biome.Precipitation> cir) {
        Biome.Precipitation навязано = Weather.навязано;
        if (навязано != null) {
            cir.setReturnValue(навязано);
        }
    }
}

