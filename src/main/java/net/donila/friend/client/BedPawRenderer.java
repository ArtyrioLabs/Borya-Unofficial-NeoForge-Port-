/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BedPart
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.resources.ResourceLocation
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack.Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.LevelRenderer
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.home.BoryaBeds;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;

@Environment(value=EnvType.CLIENT)
public final class BedPawRenderer {
    private static final ResourceLocation ЛАПКА = McFriend.id("textures/block/borya_paw.png");
    private static final float ПИКСЕЛЬ = 0.015625f;
    static final float ШИРЕ = 0.375f;
    static final float ДЛИНЕ = 0.328125f;
    static final float ОТ_ИЗГОЛОВЬЯ = 0.1015625f;
    static final float ВЫСОТА = 0.5665f;
    private static final double ВИДНО = 48.0;
    private static long[] кровати = new long[0];

    private BedPawRenderer() {
    }

    public static void accept(BoryaBeds пакет) {
        кровати = пакет.heads();
    }

    public static void forget() {
        кровати = new long[0];
    }

    static float[][] углы(Direction смотрит) {
        float кИзголовьюX = смотрит.getStepX();
        float кИзголовьюZ = смотрит.getStepZ();
        float поперёкX = -кИзголовьюZ;
        float поперёкZ = кИзголовьюX;
        float[][] текстура = new float[][]{{0.0f, 0.0f}, {1.0f, 0.0f}, {1.0f, 1.0f}, {0.0f, 1.0f}};
        float[][] углы = new float[4][];
        for (int i = 0; i < 4; ++i) {
            float поперёк = (текстура[i][0] - 0.5f) * 0.375f;
            float отИзголовья = 0.1015625f + текстура[i][1] * 0.328125f;
            float x = 0.5f + кИзголовьюX * (0.5f - отИзголовья) + поперёкX * поперёк;
            float z = 0.5f + кИзголовьюZ * (0.5f - отИзголовья) + поперёкZ * поперёк;
            углы[i] = new float[]{x, z, текстура[i][0], текстура[i][1]};
        }
        return углы;
    }

    public static void render(WorldRenderContext context) {
        if (кровати.length == 0) {
            return;
        }
        ClientLevel мир = context.world();
        MultiBufferSource буферы = context.consumers();
        if (мир == null || буферы == null) {
            return;
        }
        Vec3 камера = context.camera().getPosition();
        PoseStack стопка = context.matrixStack();
        VertexConsumer кисть = null;
        for (long к : кровати) {
            BlockState s;
            BlockPos где = BlockPos.of((long)к);
            if (где.distToCenterSqr((Position)камера) > 2304.0 || !((s = мир.getBlockState(где)).getBlock() instanceof BedBlock) || s.getValue((Property)BedBlock.PART) != BedPart.HEAD) continue;
            if (кисть == null) {
                кисть = буферы.getBuffer(RenderType.entityCutoutNoCull((ResourceLocation)ЛАПКА));
            }
            int свет = LevelRenderer.getLightColor((BlockAndTintGetter)мир, (BlockPos)где);
            стопка.pushPose();
            стопка.translate((double)где.getX() - камера.x, (double)где.getY() - камера.y, (double)где.getZ() - камера.z);
            PoseStack.Pose поза = стопка.last();
            for (float[] у : BedPawRenderer.углы((Direction)s.getValue((Property)BedBlock.FACING))) {
                кисть.addVertex(поза, у[0], 0.5665f, у[1]).setColor(255, 255, 255, 255).setUv(у[2], у[3]).setOverlay(OverlayTexture.NO_OVERLAY).setLight(свет).setNormal(поза, 0.0f, 1.0f, 0.0f);
            }
            стопка.popPose();
        }
    }
}

