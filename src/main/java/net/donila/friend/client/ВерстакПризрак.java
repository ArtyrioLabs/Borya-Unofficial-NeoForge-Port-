/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult.Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.phys.BlockHitResult
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.client.renderer.Sheets
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.LevelRenderer
 */
package net.donila.friend.client;

import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;

@Environment(value=EnvType.CLIENT)
public final class ВерстакПризрак {
    private static final int АЛЬФА = 120;
    private static boolean ждёт;
    private static boolean печка;

    private ВерстакПризрак() {
    }

    public static void показ(boolean on, boolean печь) {
        ждёт = on;
        печка = печь;
    }

    public static void forget() {
        ждёт = false;
    }

    public static void render(WorldRenderContext context) {
        BlockHitResult прицел;
        HitResult ItemParticleOption;
        if (!ждёт) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        ClientLevel мир = context.world();
        MultiBufferSource буферы = context.consumers();
        if (мир == null || буферы == null || mc.player == null || !((ItemParticleOption = mc.hitResult) instanceof BlockHitResult) || (прицел = (BlockHitResult)ItemParticleOption).getType() != HitResult.Type.BLOCK) {
            return;
        }
        BlockPos клетка = мир.getBlockState(прицел.getBlockPos()).canBeReplaced() ? прицел.getBlockPos() : прицел.getBlockPos().relative(прицел.getDirection());
        BlockState верстак = (печка ? Blocks.FURNACE : Blocks.CRAFTING_TABLE).defaultBlockState();
        BakedModel модель = mc.getBlockRenderer().getBlockModel(верстак);
        Vec3 камера = context.camera().getPosition();
        PoseStack стопка = context.matrixStack();
        стопка.pushPose();
        стопка.translate((double)клетка.getX() - камера.x, (double)клетка.getY() - камера.y, (double)клетка.getZ() - камера.z);
        стопка.translate(0.5f, 0.5f, 0.5f);
        стопка.scale(0.996f, 0.996f, 0.996f);
        стопка.translate(-0.5f, -0.5f, -0.5f);
        Прозрачно кисть = new Прозрачно(буферы.getBuffer(Sheets.translucentCullBlockSheet()), ВерстакПризрак.можно(мир, клетка));
        mc.getBlockRenderer().getModelRenderer().renderModel(стопка.last(), (VertexConsumer)кисть, верстак, модель, 1.0f, 1.0f, 1.0f, LevelRenderer.getLightColor((BlockAndTintGetter)мир, (BlockPos)клетка), OverlayTexture.NO_OVERLAY);
        стопка.popPose();
    }

    private static boolean можно(ClientLevel мир, BlockPos p) {
        BlockState там = мир.getBlockState(p);
        if (!(там.canBeReplaced() && там.getFluidState().isEmpty() && мир.getBlockState(p.below()).isFaceSturdy((BlockGetter)мир, p.below(), Direction.UP))) {
            return false;
        }
        return мир.getEntitiesOfClass(LivingEntity.class, new AABB(p), e -> e instanceof Player || e instanceof BoryaEntity).isEmpty();
    }

    @Environment(value=EnvType.CLIENT)
    private record Прозрачно(VertexConsumer кисть, boolean можно) implements VertexConsumer
    {
        private int цвет(int a, int r, int g, int b) {
            int альфа = a * 120 / 255;
            return this.можно ? альфа << 24 | r << 16 | g << 8 | b : альфа << 24 | r << 16 | g * 2 / 5 << 8 | b * 2 / 5;
        }

        public VertexConsumer addVertex(float x, float y, float z) {
            this.кисть.addVertex(x, y, z);
            return this;
        }

        public VertexConsumer setColor(int r, int g, int b, int a) {
            int ц = this.цвет(a, r, g, b);
            this.кисть.setColor(ц >> 16 & 0xFF, ц >> 8 & 0xFF, ц & 0xFF, ц >>> 24);
            return this;
        }

        public VertexConsumer setUv(float u, float v) {
            this.кисть.setUv(u, v);
            return this;
        }

        public VertexConsumer setUv1(int u, int v) {
            this.кисть.setUv1(u, v);
            return this;
        }

        public VertexConsumer setUv2(int u, int v) {
            this.кисть.setUv2(u, v);
            return this;
        }

        public VertexConsumer setNormal(float x, float y, float z) {
            this.кисть.setNormal(x, y, z);
            return this;
        }

        public void addVertex(float x, float y, float z, int цвет, float u, float v, int overlay, int light, float nx, float ny, float nz) {
            this.кисть.addVertex(x, y, z, this.цвет(цвет >>> 24, цвет >> 16 & 0xFF, цвет >> 8 & 0xFF, цвет & 0xFF), u, v, overlay, light, nx, ny, nz);
        }
    }
}

