/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction.Axis
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult.Type
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.phys.BlockHitResult
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.debug.DebugRenderer
 */
package net.donila.friend.client;

import net.donila.friend.move.Breaking;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;

@Environment(value=EnvType.CLIENT)
public final class ChiselRenderer {
    private static boolean showing;

    private ChiselRenderer() {
    }

    public static void showing(boolean on) {
        showing = on;
    }

    public static void render(WorldRenderContext context) {
        BlockHitResult hit;
        Minecraft client;
        block6: {
            block5: {
                HitResult ItemParticleOption;
                if (!showing) {
                    return;
                }
                client = Minecraft.getInstance();
                if (client.level == null || client.player == null || !((ItemParticleOption = client.hitResult) instanceof BlockHitResult)) break block5;
                hit = (BlockHitResult)ItemParticleOption;
                if (client.hitResult.getType() == HitResult.Type.BLOCK) break block6;
            }
            return;
        }
        BlockPos pos = hit.getBlockPos();
        BlockState state = client.level.getBlockState(pos);
        if (state.isAir()) {
            return;
        }
        double ticks = Breaking.ticks((BlockGetter)client.level, pos, state, (LivingEntity)client.player);
        String line = ticks >= 1000000.0 ? "не сломать" : String.format("%.1f тика · %.2f сек", ticks, ticks / 20.0);
        double top = state.getShape((BlockGetter)client.level, pos).isEmpty() ? 1.0 : state.getShape((BlockGetter)client.level, pos).max(Direction.Axis.Y);
        DebugRenderer.renderFloatingText((PoseStack)context.matrixStack(), (MultiBufferSource)context.consumers(), (String)line, (double)((double)pos.getX() + 0.5), (double)((double)pos.getY() + top + 0.55), (double)((double)pos.getZ() + 0.5), (int)-1, (float)0.012f);
    }
}

