package net.donila.friend.compat.fabric.fabric.api.client.rendering.v1;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import org.joml.Matrix4f;

public interface WorldRenderContext {
    PoseStack matrixStack();
    MultiBufferSource consumers();
    Camera camera();
    ClientLevel world();
    DeltaTracker tickCounter();
    Matrix4f positionMatrix();
}
