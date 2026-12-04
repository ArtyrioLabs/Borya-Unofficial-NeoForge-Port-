/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider.Context
 *  net.minecraft.client.model.HumanoidModel
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.renderer.entity.HumanoidMobRenderer
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.client.FaceLayer;
import net.donila.friend.face.Peeper;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;

@Environment(value=EnvType.CLIENT)
public class PeeperRenderer
extends HumanoidMobRenderer<Peeper, PlayerModel<Peeper>> {
    private static final ResourceLocation SKIN = McFriend.id("textures/entity/borya2.png");

    public PeeperRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER_SLIM), true), 0.5f);
        this.addLayer(new FaceLayer(this));
    }

    public ResourceLocation getTextureLocation(Peeper peeper) {
        return SKIN;
    }
}

