/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.PayloadTypeRegistry
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayConnectionEvents
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData.Factory
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.core.HolderLookup.Provider
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.entity;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.entity.МирЗагружен;
import net.donila.friend.item.КиркаХозяйки;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Teleport;
import net.donila.friend.task.Уход;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.PayloadTypeRegistry;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;

public final class Появление
extends SavedData {
    private static final String ИМЯ = "mcfriend_borya_appeared";
    private static final SavedData.Factory<Появление> FACTORY = new SavedData.Factory<>(Появление::new, Появление::load, null);
    private static final long ПЕРВЫЕ_ДНИ = 1L;
    public static boolean первыеДниНаСтенде;
    private static final boolean СТЕНД;
    private static final long НОВЫЙ_МИР = 1200L;
    private boolean решено;
    private static final Set<UUID> ЗАГРУЖЕНЫ;

    public static boolean первыеДни(Level мир) {
        return (!СТЕНД || первыеДниНаСтенде) && мир.getDayTime() / 24000L < 1L;
    }

    private Появление() {
    }

    private static Появление load(CompoundTag тег, HolderLookup.Provider реестры) {
        Появление память = new Появление();
        память.решено = тег.getBoolean("решено");
        return память;
    }

    public CompoundTag save(CompoundTag тег, HolderLookup.Provider реестры) {
        тег.putBoolean("решено", this.решено);
        return тег;
    }

    public static void register() {
        ServerPlayConnectionEvents.JOIN.register((связь, отправитель, сервер) -> Появление.вошёл(связь.getPlayer(), сервер));
        ServerPlayConnectionEvents.DISCONNECT.register((связь, сервер) -> ЗАГРУЖЕНЫ.remove(связь.getPlayer().getUUID()));
        PayloadTypeRegistry.playC2S().register(МирЗагружен.TYPE, МирЗагружен.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(МирЗагружен.TYPE, (знак, context) -> context.server().execute(() -> Появление.загрузился(context.player())));
    }

    public static void загрузился(ServerPlayer игрок) {
        if (игрок != null) {
            ЗАГРУЖЕНЫ.add(игрок.getUUID());
        }
    }

    static boolean загружен(Player игрок) {
        return ЗАГРУЖЕНЫ.contains(игрок.getUUID());
    }

    public static void поздороваться(BoryaEntity боря) {
        if (!Lines.знаем(Lines.ПЕРВАЯ_ФРАЗА)) {
            боря.поздороваться(false);
            return;
        }
        for (Player игрок : боря.level().players()) {
            if (!игрок.isAlive() || игрок.isSpectator() || !Появление.загружен(игрок) || !Teleport.наЭкране(игрок, боря) || !Remark.сказать(боря, Lines.ПЕРВАЯ_ФРАЗА, null)) continue;
            боря.поздороваться(false);
            McFriend.LOGGER.info("Боря: новый мир — ты меня увидел, первая фраза");
            return;
        }
    }

    private static void вошёл(ServerPlayer игрок, MinecraftServer сервер) {
        BoryaEntity боря;
        ЗАГРУЖЕНЫ.remove(игрок.getUUID());
        if (System.getProperty("fabric-api.gametest") != null) {
            return;
        }
        ServerLevel мир = сервер.overworld();
        Появление память = (Появление)мир.getDataStorage().computeIfAbsent(FACTORY, ИМЯ);
        if (память.решено) {
            return;
        }
        память.решено = true;
        память.setDirty();
        if (мир.getGameTime() < 1200L && игрок.serverLevel() == мир && (боря = Появление.появиться(игрок)) != null) {
            боря.поздороваться(true);
        }
    }

    public static BoryaEntity появиться(ServerPlayer игрок) {
        ServerLevel мир = игрок.serverLevel();
        if (Уход.ушёл((Level)мир)) {
            McFriend.LOGGER.info("Боря: ушёл из этого мира навсегда — не появляюсь");
            return null;
        }
        BoryaEntity боря = (BoryaEntity)ModEntities.BORYA.create((Level)мир);
        if (боря == null) {
            return null;
        }
        боря.bag().setItem(35, new ItemStack((ItemLike)Items.DIRT, 64));
        боря.bag().setItem(36, new ItemStack((ItemLike)Items.DIRT, 64));
        боря.bag().setItem(27, КиркаХозяйки.новая());
        BlockPos я = игрок.blockPosition();
        BlockPos место = Spots.near((BlockGetter)мир, Spots.of((Level)мир), я, 2, 4, 4, 3, я, боря.getBbHeight());
        Vec3 где = Vec3.atBottomCenterOf((Vec3i)(место != null ? место : я));
        float поворот = (float)(Math.atan2(игрок.getZ() - где.z, игрок.getX() - где.x) * 180.0 / Math.PI) - 90.0f;
        боря.moveTo(где.x, где.y, где.z, поворот, 0.0f);
        боря.setYHeadRot(поворот);
        боря.finalizeSpawn((ServerLevelAccessor)мир, мир.getCurrentDifficultyAt(боря.blockPosition()), MobSpawnType.COMMAND, null);
        мир.addFreshEntity((Entity)боря);
        McFriend.LOGGER.info("Боря: новый мир — появился рядом с тобой, {}", (Object)боря.blockPosition().toShortString());
        return боря;
    }

    static {
        СТЕНД = System.getProperty("fabric-api.gametest") != null;
        ЗАГРУЖЕНЫ = ConcurrentHashMap.newKeySet();
    }
}

