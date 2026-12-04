/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.server.level.ServerLevel
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package net.donila.friend.mixin;

import net.donila.friend.home.Placed;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={LevelChunk.class})
public abstract class ChunkBlockChange {
    @Inject(method={"setBlockState"}, at={@At(value="RETURN")})
    private void mcfriend$сменился(BlockPos pos, BlockState state, boolean moved, CallbackInfoReturnable<BlockState> cir) {
        Level class_19372;
        BlockState было = (BlockState)cir.getReturnValue();
        if (было != null && было.getBlock() != state.getBlock() && (class_19372 = ((LevelChunk)(Object)this).getLevel()) instanceof ServerLevel) {
            ServerLevel server = (ServerLevel)class_19372;
            Placed.сменился(server, pos, было, state);
        }
    }
}

