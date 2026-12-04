/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.client.Minecraft
 *  net.minecraft.util.Mth
 *  net.minecraft.client.model.HeadedModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.AgeableListModel
 *  net.minecraft.client.model.HierarchicalModel
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.geom.ModelPart
 *  com.mojang.math.Axis
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.LivingEntityRenderer
 *  org.joml.Vector3f
 */
package net.donila.friend.client;

import java.util.Iterator;
import net.donila.friend.client.mixin.ModelHeads;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.model.HeadedModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.joml.Vector3f;

@Environment(value=EnvType.CLIENT)
public final class Heads {
    private static final float СТЕРЖЕНЬ = 1.501f;

    private Heads() {
    }

    public static Vec3 где(Entity кто, float доля) {
        LivingEntity живой;
        if (!(кто instanceof LivingEntity) || (живой = (LivingEntity)кто).isBaby()) {
            return null;
        }
        EntityRenderer рисует = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(кто);
        if (!(рисует instanceof LivingEntityRenderer)) {
            return null;
        }
        LivingEntityRenderer живойРисует = (LivingEntityRenderer)рисует;
        EntityModel модель = живойРисует.getModel();
        float тело = Mth.rotLerp((float)доля, (float)живой.yBodyRotO, (float)живой.yBodyRot);
        float голова = Mth.rotLerp((float)доля, (float)живой.yHeadRotO, (float)живой.yHeadRot);
        float наклон = Mth.lerp((float)доля, (float)живой.xRotO, (float)живой.getXRot());
        Heads.поставить(модель, живой, доля, Mth.wrapDegrees((float)(голова - тело)), наклон);
        PoseStack стек = new PoseStack();
        стек.translate(Mth.lerp((double)доля, (double)живой.xo, (double)живой.getX()), Mth.lerp((double)доля, (double)живой.yo, (double)живой.getY()), Mth.lerp((double)доля, (double)живой.zo, (double)живой.getZ()));
        стек.mulPose(Axis.YP.rotationDegrees(180.0f - тело));
        стек.scale(-1.0f, -1.0f, 1.0f);
        стек.scale(живой.getScale(), живой.getScale(), живой.getScale());
        стек.translate(0.0f, -1.501f, 0.0f);
        Лучший лучший = new Лучший();
        if (модель instanceof HeadedModel) {
            HeadedModel сГоловой = (HeadedModel)модель;
            Heads.обойти(сГоловой.getHead(), стек, лучший, false);
        } else if (модель instanceof HierarchicalModel) {
            HierarchicalModel дерево = (HierarchicalModel)модель;
            Heads.обойти(дерево.root(), стек, лучший, true);
        } else if (модель instanceof AgeableListModel) {
            AgeableListModel список = (AgeableListModel)модель;
            Iterator<ModelPart> головы = ((ModelHeads)список).mcfriend$headParts().iterator();
            while (головы.hasNext()) {
                Heads.обойти(головы.next(), стек, лучший, false);
            }
        }
        if (лучший.объём < 0.0f) {
            return null;
        }
        return new Vec3((double)лучший.середина.x(), (double)лучший.середина.y(), (double)лучший.середина.z());
    }

    private static void обойти(ModelPart деталь, PoseStack стек, Лучший лучший, boolean толькоГолова) {
        деталь.visit(стек, (поза, путь, номер, кубик) -> {
            if (толькоГолова && !путь.contains("head")) {
                return;
            }
            float объём = (кубик.maxX - кубик.minX) * (кубик.maxY - кубик.minY) * (кубик.maxZ - кубик.minZ);
            if (объём <= лучший.объём) {
                return;
            }
            лучший.объём = объём;
            лучший.середина.set((кубик.minX + кубик.maxX) / 32.0f, (кубик.minY + кубик.maxY) / 32.0f, (кубик.minZ + кубик.maxZ) / 32.0f);
            поза.pose().transformPosition(лучший.середина);
        });
    }

    private static void поставить(EntityModel модель, LivingEntity живой, float доля, float головаВбок, float наклон) {
        float шаг = живой.walkAnimation.position(доля);
        float размах = Math.min(1.0f, живой.walkAnimation.speed(доля));
        float возраст = (float)живой.tickCount + доля;
        модель.prepareMobModel((Entity)живой, шаг, размах, доля);
        модель.setupAnim((Entity)живой, шаг, размах, возраст, головаВбок, наклон);
    }

    @Environment(value=EnvType.CLIENT)
    private static final class Лучший {
        float объём = -1.0f;
        final Vector3f середина = new Vector3f();

        private Лучший() {
        }
    }
}

