/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.client.Minecraft
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack.Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.MultiBufferSource.BufferSource
 *  net.minecraft.client.renderer.debug.DebugRenderer
 */
package net.donila.friend.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.donila.friend.debug.PathReport;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;

@Environment(value=EnvType.CLIENT)
public final class PathDebugRenderer {
    private static final RenderType LINES = RenderType.debugLineStrip((double)2.5);
    private static final Map<Integer, PathReport> REPORTS = new HashMap<Integer, PathReport>();
    private static boolean enabled = false;

    private PathDebugRenderer() {
    }

    public static void toggle() {
        enabled = !enabled;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void accept(PathReport report) {
        REPORTS.put(report.entityId(), report);
    }

    public static void forget() {
        REPORTS.clear();
    }

    public static void render(WorldRenderContext context) {
        if (!enabled || REPORTS.isEmpty()) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        PoseStack stack = context.matrixStack();
        if (client.level == null || stack == null) {
            return;
        }
        Vec3 camera = context.camera().getPosition();
        MultiBufferSource consumers = context.consumers();
        for (Map.Entry<Integer, PathReport> entry : REPORTS.entrySet()) {
            Entity friend = client.level.getEntity(entry.getKey().intValue());
            if (friend == null) continue;
            PathReport report = entry.getValue();
            stack.pushPose();
            PathDebugRenderer.labels(stack, consumers, report);
            stack.popPose();
            stack.pushPose();
            stack.translate(-camera.x, -camera.y, -camera.z);
            Vec3 from = friend.position().add(0.0, 0.6, 0.0);
            PathDebugRenderer.boxes(stack, consumers, report);
            PathDebugRenderer.route(stack, consumers, report, from);
            PathDebugRenderer.attempt(stack, consumers, report, from);
            stack.popPose();
        }
    }

    private static void boxes(PoseStack stack, MultiBufferSource consumers, PathReport report) {
        for (BlockPos pos : report.rejected()) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)new AABB(pos).inflate(0.004), (float)1.0f, (float)0.15f, (float)0.15f, (float)0.4f);
        }
        for (BlockPos pos : report.queued()) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)new AABB(pos).inflate(0.004), (float)1.0f, (float)0.9f, (float)0.2f, (float)0.3f);
        }
        if (report.target() != null) {
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)new AABB(report.target()).inflate(0.02), (float)0.2f, (float)1.0f, (float)0.35f, (float)0.55f);
        }
    }

    private static void route(PoseStack stack, MultiBufferSource consumers, PathReport report, Vec3 from) {
        List<BlockPos> points = report.route();
        if (points.isEmpty()) {
            if (report.target() != null) {
                PathDebugRenderer.strip(stack, consumers, List.of(from, Vec3.atCenterOf((Vec3i)report.target())), 0.2f, 1.0f, 0.35f);
            }
            return;
        }
        ArrayList<Vec3> line = new ArrayList<Vec3>();
        line.add(from);
        for (BlockPos pos : points) {
            line.add(PathDebugRenderer.step(pos));
        }
        PathDebugRenderer.strip(stack, consumers, line, 0.2f, 1.0f, 0.35f);
        for (int i = 0; i < points.size(); ++i) {
            boolean passed = i < report.nextNode();
            DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)PathDebugRenderer.box(points.get(i)), (float)0.2f, (float)1.0f, (float)0.35f, (float)(passed ? 0.15f : 0.45f));
        }
    }

    private static void attempt(PoseStack stack, MultiBufferSource consumers, PathReport report, Vec3 from) {
        List<BlockPos> points = report.attempt();
        if (points.isEmpty()) {
            return;
        }
        ArrayList<Vec3> line = new ArrayList<Vec3>();
        line.add(from);
        for (BlockPos pos : points) {
            line.add(PathDebugRenderer.step(pos));
        }
        PathDebugRenderer.strip(stack, consumers, line, 1.0f, 0.45f, 0.05f);
        DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)PathDebugRenderer.box(points.get(points.size() - 1)).deflate(0.28), (float)1.0f, (float)0.25f, (float)0.05f, (float)0.85f);
    }

    private static Vec3 step(BlockPos pos) {
        return new Vec3((double)pos.getX() + 0.5, (double)pos.getY() + 0.15, (double)pos.getZ() + 0.5);
    }

    private static AABB box(BlockPos pos) {
        return new AABB((double)pos.getX() + 0.25, (double)pos.getY() + 0.02, (double)pos.getZ() + 0.25, (double)pos.getX() + 0.75, (double)pos.getY() + 0.1, (double)pos.getZ() + 0.75);
    }

    private static void strip(PoseStack stack, MultiBufferSource consumers, List<Vec3> points, float r, float g, float b) {
        if (points.size() < 2) {
            return;
        }
        VertexConsumer lines = consumers.getBuffer(LINES);
        PoseStack.Pose pose = stack.last();
        for (int i = 0; i < points.size(); ++i) {
            Vec3 point = points.get(i);
            Vec3 next = points.get(Math.min(i + 1, points.size() - 1));
            Vec3 normal = next.subtract(point);
            normal = normal.lengthSqr() < 1.0E-6 ? new Vec3(0.0, 1.0, 0.0) : normal.normalize();
            lines.addVertex(pose, (float)point.x, (float)point.y, (float)point.z).setColor(r, g, b, 0.9f).setNormal(pose, (float)normal.x, (float)normal.y, (float)normal.z);
        }
        if (consumers instanceof MultiBufferSource.BufferSource) {
            MultiBufferSource.BufferSource source = (MultiBufferSource.BufferSource)consumers;
            source.endBatch(LINES);
        }
    }

    private static void labels(PoseStack stack, MultiBufferSource consumers, PathReport report) {
        if (report.target() != null) {
            PathDebugRenderer.text(stack, consumers, "ЦЕЛЬ", report.target(), -13369515);
        }
        for (BlockPos pos : report.rejected()) {
            PathDebugRenderer.text(stack, consumers, "НЕТ ПУТИ", pos, -48060);
        }
        for (BlockPos pos : report.queued()) {
            PathDebugRenderer.text(stack, consumers, "в очереди", pos, -8909);
        }
    }

    private static void text(PoseStack stack, MultiBufferSource consumers, String label, BlockPos pos, int color) {
        DebugRenderer.renderFloatingText((PoseStack)stack, (MultiBufferSource)consumers, (String)label, (double)((double)pos.getX() + 0.5), (double)((double)pos.getY() + 1.1), (double)((double)pos.getZ() + 0.5), (int)color);
    }
}

