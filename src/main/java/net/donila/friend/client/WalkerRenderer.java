/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider.Context
 *  net.minecraft.client.model.PlayerModel
 *  com.mojang.math.Axis
 *  net.minecraft.client.renderer.entity.HumanoidMobRenderer
 */
package net.donila.friend.client;

import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.PlayerModel;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;

@Environment(value=EnvType.CLIENT)
public class WalkerRenderer
extends HumanoidMobRenderer<WalkerEntity, PlayerModel<WalkerEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.withDefaultNamespace((String)"textures/entity/player/slim/alex.png");
    private final ResourceLocation skin;

    public WalkerRenderer(EntityRendererProvider.Context context) {
        this(context, TEXTURE);
    }

    protected WalkerRenderer(EntityRendererProvider.Context context, ResourceLocation skin) {
        this(context, skin, (PlayerModel<WalkerEntity>)new PlayerModel(context.bakeLayer(ModelLayers.PLAYER_SLIM), true));
    }

    protected WalkerRenderer(EntityRendererProvider.Context context, ResourceLocation skin, PlayerModel<WalkerEntity> модель) {
        super(context, модель, 0.5f);
        this.skin = skin;
    }

    public ResourceLocation getTextureLocation(WalkerEntity entity) {
        return this.skin;
    }

    protected void setupRotations(WalkerEntity walker, PoseStack stack, float bob, float bodyRot, float partial, float scale) {
        float swim = walker.getSwimAmount(partial);
        if (swim <= 0.0f) {
            super.setupRotations(walker, stack, bob, bodyRot, partial, scale);
            return;
        }
        super.setupRotations(walker, stack, bob, bodyRot, partial, scale);
        float lie = walker.isInWater() ? -90.0f - walker.getViewXRot(partial) : -90.0f;
        stack.mulPose(Axis.XP.rotationDegrees(Mth.lerp((float)swim, (float)0.0f, (float)lie)));
        if (walker.isVisuallySwimming()) {
            stack.translate(0.0f, -1.0f, 0.3f);
        }
    }
}

