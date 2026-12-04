/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider.Context
 *  net.minecraft.client.model.HumanoidModel
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.client.BoryaModel;
import net.donila.friend.client.BubbleHud;
import net.donila.friend.client.Bubbles;
import net.donila.friend.client.FaceLayer;
import net.donila.friend.client.WalkerRenderer;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;

@Environment(value=EnvType.CLIENT)
public class BoryaRenderer
extends WalkerRenderer {
    private static final ResourceLocation SKIN = McFriend.id("textures/entity/borya2.png");

    public BoryaRenderer(EntityRendererProvider.Context context) {
        super(context, SKIN, new BoryaModel(context.bakeLayer(ModelLayers.PLAYER_SLIM), true));
        this.addLayer((RenderLayer)new FaceLayer((RenderLayerParent)this));
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_SLIM_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_SLIM_OUTER_ARMOR)), context.getModelManager()));
    }

    public Vec3 getRenderOffset(WalkerEntity who, float доляКадра) {
        return who.isCrouching() ? new Vec3(0.0, -0.125, 0.0) : super.getRenderOffset(who, доляКадра);
    }

    public void render(WalkerEntity who, float поворот, float доляКадра, PoseStack поза, MultiBufferSource буферы, int свет) {
        ((PlayerModel)this.getModel()).crouching = who.isCrouching();
        super.render(who, поворот, доляКадра, поза, буферы, свет);
        if (BubbleHud.надГоловой()) {
            Bubbles.draw((Entity)who, поза, буферы, свет);
        }
    }
}

