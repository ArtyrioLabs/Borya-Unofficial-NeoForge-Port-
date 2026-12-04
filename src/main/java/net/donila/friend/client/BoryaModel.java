/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.Items
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.client.model.HumanoidModel.ArmPose
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.model.geom.ModelPart
 */
package net.donila.friend.client;

import java.util.List;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Pose;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;

@Environment(value=EnvType.CLIENT)
final class BoryaModel
extends PlayerModel<WalkerEntity> {
    private static final float РУКА_ВПЕРЁД = -0.8f;

    BoryaModel(ModelPart корень) {
        this(корень, true);
    }

    BoryaModel(ModelPart корень, boolean slim) {
        super(корень, slim);
    }

    public void prepareMobModel(WalkerEntity who, float шаг, float размах, float доля) {
        this.rightArmPose = who.isUsingItem() && who.getUseItem().is(Items.BOW) ? HumanoidModel.ArmPose.BOW_AND_ARROW : HumanoidModel.ArmPose.EMPTY;
        this.leftArmPose = who.isUsingItem() && who.getUsedItemHand() == InteractionHand.OFF_HAND && who.getUseItem().is(Items.SHIELD) ? HumanoidModel.ArmPose.BLOCK : HumanoidModel.ArmPose.EMPTY;
        super.prepareMobModel(who, шаг, размах, доля);
    }

    public void setupAnim(WalkerEntity who, float шаг, float размах, float время, float голова, float наклон) {
        BoryaEntity боря;
        boolean показывает;
        super.setupAnim(who, шаг, размах, время, голова, наклон);
        if (who.hasPose(Pose.SLEEPING)) {
            for (ModelPart часть : List.of(this.rightArm, this.leftArm, this.rightLeg, this.leftLeg)) {
                часть.xRot = 0.0f;
                часть.yRot = 0.0f;
                часть.zRot = 0.0f;
            }
            this.rightSleeve.copyFrom(this.rightArm);
            this.leftSleeve.copyFrom(this.leftArm);
            this.rightPants.copyFrom(this.rightLeg);
            this.leftPants.copyFrom(this.leftLeg);
            return;
        }
        boolean bl = показывает = who instanceof BoryaEntity && (боря = (BoryaEntity)who).показывает();
        if (показывает || who.getOffhandItem().is(ItemTags.FLOWERS) || who.getOffhandItem().is(ItemTags.FISHES) || who.getOffhandItem().is(ItemTags.SWORDS) || who.getOffhandItem().is(ItemTags.AXES)) {
            this.leftArm.xRot = -0.8f;
            this.leftArm.yRot = 0.0f;
            this.leftArm.zRot = 0.0f;
            this.leftSleeve.copyFrom(this.leftArm);
        }
    }
}

