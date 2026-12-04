/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.ExperienceOrb
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.decoration.HangingEntity
 *  net.minecraft.world.entity.item.FallingBlockEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.network.syncher.SynchedEntityData.DataItem
 *  net.minecraft.network.syncher.SynchedEntityData.DataValue
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type
 *  net.minecraft.network.RegistryFriendlyByteBuf
 *  net.minecraft.network.codec.ByteBufCodecs
 *  net.minecraft.network.codec.StreamCodec
 */
package net.donila.friend.okno;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.mixin.SynchedEntityDataAccess;
import net.donila.friend.okno.МирВокругБори;
import net.donila.friend.okno.ОкноБориФигура;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record ОкноБориСущества(List<Существо> кто) implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<ОкноБориСущества> TYPE = new CustomPacketPayload.Type(McFriend.id("borya_window_beings"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ОкноБориСущества> CODEC = StreamCodec.of(ОкноБориСущества::записать, ОкноБориСущества::прочитать);
    public static final double ВОКРУГ = 30.0;
    public static final int НЕ_БОЛЬШЕ = 48;
    private static final int КОНЕЦ = 255;

    public static ОкноБориСущества из(BoryaEntity боря) {
        AABB где = боря.getBoundingBox().inflate(30.0);
        List<Entity> рядом = боря.level().getEntities((Entity)боря, где, e -> !e.isRemoved() && !e.isSpectator() && e.getType() != EntityType.MARKER && e.getType() != EntityType.INTERACTION && e.getType() != EntityType.AREA_EFFECT_CLOUD && МирВокругБори.видноБоре(боря, e.getX(), e.getY() + 0.1, e.getZ()));
        рядом.sort(Comparator.comparingInt((Entity e) -> e instanceof LivingEntity ? 0 : 1).thenComparingDouble(боря::distanceToSqr));
        ArrayList<Существо> кто = new ArrayList<Существо>();
        for (Entity e2 : рядом.subList(0, Math.min(48, рядом.size()))) {
            кто.add(ОкноБориСущества.снять(e2));
        }
        return new ОкноБориСущества(кто);
    }

    static Существо снять(Entity e) {
        if (!(e instanceof LivingEntity)) {
            ArrayList числа = new ArrayList();
            for (SynchedEntityData.DataItem<?> ч : ((SynchedEntityDataAccess)e.getEntityData()).mcfriend$все()) {
                if (ч == null) continue;
                числа.add(ч.value());
            }
            ArrayList<ItemStack> пусто = new ArrayList<ItemStack>(ОкноБориФигура.МЕСТА.size());
            for (int i = 0; i < ОкноБориФигура.МЕСТА.size(); ++i) {
                пусто.add(ItemStack.EMPTY);
            }
            return new Существо(e.getId(), BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()), e.getX(), e.getY(), e.getZ(), e.getYRot(), e.getXRot(), e.getYRot(), e.getYRot(), e.tickCount, числа, пусто, 0.0f, true, 0, 0, null, ОкноБориСущества.особое(e));
        }
        LivingEntity живое = (LivingEntity)e;
        return ОкноБориСущества.снятьЖивое(живое);
    }

    static int особое(Entity e) {
        if (e instanceof FallingBlockEntity) {
            FallingBlockEntity падает = (FallingBlockEntity)e;
            return Block.getId((BlockState)падает.getBlockState());
        }
        if (e instanceof HangingEntity) {
            HangingEntity висит = (HangingEntity)e;
            return висит.getDirection().get3DDataValue();
        }
        if (e instanceof ExperienceOrb) {
            ExperienceOrb шарик = (ExperienceOrb)e;
            return шарик.getValue();
        }
        return 0;
    }

    static Существо снятьЖивое(LivingEntity e) {
        GameProfile gameProfile;
        ArrayList числа = new ArrayList();
        for (SynchedEntityData.DataItem<?> ч : ((SynchedEntityDataAccess)e.getEntityData()).mcfriend$все()) {
            if (ч == null) continue;
            числа.add(ч.value());
        }
        ArrayList<ItemStack> вещи = new ArrayList<ItemStack>(ОкноБориФигура.МЕСТА.size());
        for (EquipmentSlot место : ОкноБориФигура.МЕСТА) {
            вещи.add(e.getItemBySlot(место).copy());
        }
        int n = e.getId();
        ResourceLocation class_29602 = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
        double d = e.getX();
        double d2 = e.getY();
        double d3 = e.getZ();
        float f = e.getYRot();
        float f2 = e.getXRot();
        float f3 = e.yBodyRot;
        float f4 = e.yHeadRot;
        int n2 = e.tickCount;
        float f5 = e.attackAnim;
        boolean bl = e.swingingArm != InteractionHand.OFF_HAND;
        int n3 = e.hurtTime;
        int n4 = e.deathTime;
        if (e instanceof Player) {
            Player игрок = (Player)e;
            gameProfile = игрок.getGameProfile();
        } else {
            gameProfile = null;
        }
        return new Существо(n, class_29602, d, d2, d3, f, f2, f3, f4, n2, числа, вещи, f5, bl, n3, n4, gameProfile, 0);
    }

    private static void записать(RegistryFriendlyByteBuf buf, ОкноБориСущества с) {
        buf.writeVarInt(с.кто.size());
        for (Существо к : с.кто) {
            buf.writeVarInt(к.номер);
            buf.writeResourceLocation(к.вид);
            buf.writeDouble(к.x);
            buf.writeDouble(к.y);
            buf.writeDouble(к.z);
            buf.writeFloat(к.поворот);
            buf.writeFloat(к.наклон);
            buf.writeFloat(к.тело);
            buf.writeFloat(к.голова);
            buf.writeVarInt(к.тик);
            for (SynchedEntityData.DataValue<?> ч : к.числа) {
                ч.write(buf);
            }
            buf.writeByte(255);
            for (ItemStack вещь : к.вещи) {
                ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, вещь);
            }
            buf.writeFloat(к.замах);
            buf.writeBoolean(к.правой);
            buf.writeVarInt(к.боль);
            buf.writeVarInt(к.смерть);
            buf.writeBoolean(к.профиль != null);
            if (к.профиль != null) {
                ByteBufCodecs.GAME_PROFILE.encode(buf, к.профиль);
            }
            buf.writeVarInt(к.особое);
        }
    }

    private static ОкноБориСущества прочитать(RegistryFriendlyByteBuf buf) {
        int сколько = buf.readVarInt();
        ArrayList<Существо> кто = new ArrayList<Существо>(сколько);
        for (int n = 0; n < сколько; ++n) {
            int номер = buf.readVarInt();
            ResourceLocation вид = buf.readResourceLocation();
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();
            float поворот = buf.readFloat();
            float наклон = buf.readFloat();
            float тело = buf.readFloat();
            float голова = buf.readFloat();
            int тик = buf.readVarInt();
            ArrayList<SynchedEntityData.DataValue<?>> числа = new ArrayList<>();
            short номерЧисла = buf.readUnsignedByte();
            while (номерЧисла != 255) {
                числа.add(SynchedEntityData.DataValue.read((RegistryFriendlyByteBuf)buf, (int)номерЧисла));
                номерЧисла = buf.readUnsignedByte();
            }
            ArrayList<ItemStack> вещи = new ArrayList<ItemStack>(ОкноБориФигура.МЕСТА.size());
            for (int i = 0; i < ОкноБориФигура.МЕСТА.size(); ++i) {
                вещи.add(ItemStack.OPTIONAL_STREAM_CODEC.decode(buf));
            }
            float замах = buf.readFloat();
            boolean правой = buf.readBoolean();
            int боль = buf.readVarInt();
            int смерть = buf.readVarInt();
            GameProfile профиль = buf.readBoolean() ? ByteBufCodecs.GAME_PROFILE.decode(buf) : null;
            int особое = buf.readVarInt();
            кто.add(new Существо(номер, вид, x, y, z, поворот, наклон, тело, голова, тик, числа, вещи, замах, правой, боль, смерть, профиль, особое));
        }
        return new ОкноБориСущества(кто);
    }

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public record Существо(int номер, ResourceLocation вид, double x, double y, double z, float поворот, float наклон, float тело, float голова, int тик, List<SynchedEntityData.DataValue<?>> числа, List<ItemStack> вещи, float замах, boolean правой, int боль, int смерть, GameProfile профиль, int особое) {
    }
}

