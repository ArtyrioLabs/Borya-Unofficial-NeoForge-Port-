/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.world.phys.AABB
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
import net.donila.friend.entity.FriendEntity;
import net.donila.friend.perception.Eyes;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;

@Environment(value=EnvType.CLIENT)
public final class EyesDebugRenderer {
    private static final double MAX_DISTANCE = 48.0;
    private static final long RECOUNT_EVERY_MS = 100L;
    private static final double FIELD_OF_VIEW = 0.5;
    private static final double CONE_LENGTH = 3.0;
    private static final double AXIS_LENGTH = 4.5;
    private static final int CONE_SEGMENTS = 16;
    private static final RenderType LINES = RenderType.debugLineStrip((double)2.0);
    private static boolean enabled = false;
    private static final Map<Integer, List<Eyes.Sighting>> CACHE = new HashMap<Integer, List<Eyes.Sighting>>();
    private static long lastRecount = 0L;

    private EyesDebugRenderer() {
    }

    public static void toggle() {
        enabled = !enabled;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void render(WorldRenderContext context) {
        if (!enabled) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        PoseStack stack = context.matrixStack();
        if (client.level == null || stack == null) {
            return;
        }
        Vec3 camera = context.camera().getPosition();
        MultiBufferSource consumers = context.consumers();
        if (System.currentTimeMillis() - lastRecount >= 100L) {
            lastRecount = System.currentTimeMillis();
            CACHE.clear();
        }
        stack.pushPose();
        stack.translate(-camera.x, -camera.y, -camera.z);
        for (Entity entity : client.level.entitiesForRendering()) {
            FriendEntity friend;
            if (!(entity instanceof FriendEntity) || (friend = (FriendEntity)entity).distanceToSqr(camera) > 2304.0) continue;
            List<Eyes.Sighting> sightings = CACHE.computeIfAbsent(friend.getId(), id -> Eyes.inspect(friend));
            for (Eyes.Sighting sighting : sightings) {
                float[] rgb = EyesDebugRenderer.colorOf(sighting.verdict());
                AABB box = new AABB(sighting.pos()).inflate(0.002);
                DebugRenderer.renderFilledBox((PoseStack)stack, (MultiBufferSource)consumers, (AABB)box, (float)rgb[0], (float)rgb[1], (float)rgb[2], (float)0.35f);
            }
            EyesDebugRenderer.drawViewCone(stack, consumers, friend.getEyePosition(), Eyes.gaze(friend));
        }
        stack.popPose();
    }

    private static void drawViewCone(PoseStack stack, MultiBufferSource consumers, Vec3 eye, Vec3 look) {
        Vec3 axis = look.normalize();
        Vec3 helper = Math.abs(axis.y) > 0.99 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
        Vec3 right = axis.cross(helper).normalize();
        Vec3 up = axis.cross(right).normalize();
        double cos = 0.5;
        double sin = Math.sqrt(1.0 - cos * cos);
        ArrayList<Vec3> rim = new ArrayList<Vec3>(16);
        for (int i = 0; i < 16; ++i) {
            double angle = Math.PI * 2 * (double)i / 16.0;
            Vec3 direction = axis.scale(cos).add(right.scale(sin * Math.cos(angle))).add(up.scale(sin * Math.sin(angle)));
            rim.add(eye.add(direction.scale(3.0)));
        }
        ArrayList<Vec3> path = new ArrayList<Vec3>();
        for (Vec3 point : rim) {
            path.add(eye);
            path.add(point);
        }
        path.add(eye);
        path.add(eye.add(axis.scale(4.5)));
        path.add(eye);
        path.addAll(rim);
        path.add((Vec3)rim.get(0));
        VertexConsumer lines = consumers.getBuffer(LINES);
        PoseStack.Pose pose = stack.last();
        for (int i = 0; i < path.size(); ++i) {
            Vec3 point = (Vec3)path.get(i);
            Vec3 next = (Vec3)path.get(Math.min(i + 1, path.size() - 1));
            Vec3 normal = next.subtract(point);
            normal = normal.lengthSqr() < 1.0E-6 ? axis : normal.normalize();
            lines.addVertex(pose, (float)point.x, (float)point.y, (float)point.z).setColor(1.0f, 0.95f, 0.35f, 0.85f).setNormal(pose, (float)normal.x, (float)normal.y, (float)normal.z);
        }
        if (consumers instanceof MultiBufferSource.BufferSource) {
            MultiBufferSource.BufferSource source = (MultiBufferSource.BufferSource)consumers;
            source.endBatch(LINES);
        }
    }

    private static float[] colorOf(Eyes.Verdict verdict) {
        float[] fArray;
        switch (verdict) {
            default: {
                throw new MatchException(null, null);
            }
            case SEEN: {
                float[] fArray2 = new float[3];
                fArray2[0] = 0.2f;
                fArray2[1] = 1.0f;
                fArray = fArray2;
                fArray2[2] = 0.3f;
                break;
            }
            case BURIED: {
                float[] fArray3 = new float[3];
                fArray3[0] = 0.5f;
                fArray3[1] = 0.5f;
                fArray = fArray3;
                fArray3[2] = 0.5f;
                break;
            }
            case OUT_OF_VIEW: {
                float[] fArray4 = new float[3];
                fArray4[0] = 0.25f;
                fArray4[1] = 0.6f;
                fArray = fArray4;
                fArray4[2] = 1.0f;
                break;
            }
            case BLOCKED: {
                float[] fArray5 = new float[3];
                fArray5[0] = 1.0f;
                fArray5[1] = 0.55f;
                fArray = fArray5;
                fArray5[2] = 0.1f;
                break;
            }
            case TOO_DARK: {
                float[] fArray6 = new float[3];
                fArray6[0] = 0.7f;
                fArray6[1] = 0.25f;
                fArray = fArray6;
                fArray6[2] = 0.95f;
            }
        }
        return fArray;
    }
}

