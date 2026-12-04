/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$DestFactor
 *  com.mojang.blaze3d.platform.GlStateManager$SourceFactor
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat.Mode
 *  net.minecraft.client.Minecraft
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack.Pose
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.debug.DebugRenderer
 *  com.mojang.blaze3d.vertex.MeshData
 */
package net.donila.friend.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.donila.friend.debug.BoxReport;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.debug.DebugRenderer;
import com.mojang.blaze3d.vertex.MeshData;

@Environment(value=EnvType.CLIENT)
public final class BoxRenderer {
    private static final float[] EDGE = new float[]{1.0f, 0.82f, 0.15f};
    private static final float[] FIRST = new float[]{0.35f, 0.85f, 1.0f};
    private static final float[] SECOND = new float[]{1.0f, 0.45f, 0.35f};
    private static final double FAR = 192.0;
    private static BoxReport shown = BoxReport.none();

    private BoxRenderer() {
    }

    public static void accept(BoxReport report) {
        shown = report;
    }

    public static void forget() {
        shown = BoxReport.none();
    }

    public static void render(WorldRenderContext context) {
        AABB whole;
        BoxReport box = shown;
        if (!box.hasA() && !box.hasB()) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        PoseStack stack = context.matrixStack();
        if (client.level == null || stack == null) {
            return;
        }
        Vec3 camera = context.camera().getPosition();
        MultiBufferSource consumers = context.consumers();
        stack.pushPose();
        stack.translate(-camera.x, -camera.y, -camera.z);
        if (box.hasA() && box.hasB() && (whole = BoxRenderer.whole(box.a(), box.b())).getCenter().distanceTo(camera) < 192.0) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)whole.deflate(0.01), (float)EDGE[0], (float)EDGE[1], (float)EDGE[2], (float)0.06f);
        }
        if (box.hasA()) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)new AABB(box.a()).inflate(0.01), (float)FIRST[0], (float)FIRST[1], (float)FIRST[2], (float)0.55f);
        }
        if (box.hasB()) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)new AABB(box.b()).inflate(0.01), (float)SECOND[0], (float)SECOND[1], (float)SECOND[2], (float)0.55f);
        }
        BoxRenderer.lines(stack, box);
        stack.popPose();
    }

    private static void lines(PoseStack stack, BoxReport box) {
        if (!box.hasA() || !box.hasB()) {
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        RenderSystem.lineWidth((float)3.0f);
        RenderSystem.depthMask((boolean)false);
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);
        BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);
        BoxRenderer.edges(buffer, stack, BoxRenderer.whole(box.a(), box.b()));
        BufferUploader.drawWithShader((MeshData)buffer.buildOrThrow());
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.depthMask((boolean)true);
        RenderSystem.disableBlend();
    }

    private static AABB whole(BlockPos a, BlockPos b) {
        return new AABB((double)Math.min(a.getX(), b.getX()), (double)Math.min(a.getY(), b.getY()), (double)Math.min(a.getZ(), b.getZ()), (double)Math.max(a.getX(), b.getX()) + 1.0, (double)Math.max(a.getY(), b.getY()) + 1.0, (double)Math.max(a.getZ(), b.getZ()) + 1.0);
    }

    private static void edges(BufferBuilder buffer, PoseStack stack, AABB b) {
        double[][] corners = new double[][]{{b.minX, b.minZ}, {b.maxX, b.minZ}, {b.maxX, b.maxZ}, {b.minX, b.maxZ}};
        for (int i = 0; i < 4; ++i) {
            double[] a = corners[i];
            double[] c = corners[(i + 1) % 4];
            BoxRenderer.edge(buffer, stack, a[0], b.minY, a[1], c[0], b.minY, c[1]);
            BoxRenderer.edge(buffer, stack, a[0], b.maxY, a[1], c[0], b.maxY, c[1]);
            BoxRenderer.edge(buffer, stack, a[0], b.minY, a[1], a[0], b.maxY, a[1]);
        }
    }

    private static void edge(BufferBuilder buffer, PoseStack stack, double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0E-9) {
            return;
        }
        float nx = (float)(dx / len);
        float ny = (float)(dy / len);
        float nz = (float)(dz / len);
        PoseStack.Pose pose = stack.last();
        buffer.addVertex(pose, (float)x1, (float)y1, (float)z1).setColor(EDGE[0], EDGE[1], EDGE[2], 1.0f).setNormal(pose, nx, ny, nz);
        buffer.addVertex(pose, (float)x2, (float)y2, (float)z2).setColor(EDGE[0], EDGE[1], EDGE[2], 1.0f).setNormal(pose, nx, ny, nz);
    }
}

