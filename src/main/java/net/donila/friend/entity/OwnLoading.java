/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
 *  net.minecraft.world.entity.Entity.RemovalReason
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData.Factory
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.server.level.ServerChunkCache
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.TicketType
 *  net.minecraft.core.HolderLookup.Provider
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.entity;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.mind.Settings;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;

public final class OwnLoading
extends SavedData {
    private static final String ИМЯ = "mcfriend_own_loading";
    public static final SavedData.Factory<OwnLoading> FACTORY = new SavedData.Factory<>(OwnLoading::new, OwnLoading::load, null);
    public static final TicketType<ChunkPos> БИЛЕТ = TicketType.create((String)"mcfriend_borya", Comparator.comparingLong(ChunkPos::toLong));
    private static final int БУДИТЬ = 1200;
    public static final TicketType<ChunkPos> БУДИЛЬНИК = TicketType.create((String)"mcfriend_borya_wake", Comparator.comparingLong(ChunkPos::toLong), (int)1200);
    private final Map<UUID, Long> где = new HashMap<UUID, Long>();

    public static OwnLoading of(ServerLevel level) {
        return (OwnLoading)level.getDataStorage().computeIfAbsent(FACTORY, ИМЯ);
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(OwnLoading::разбудить);
    }

    private static void разбудить(MinecraftServer server) {
        int радиус = Settings.get().ownLoading();
        for (ServerLevel level : server.getAllLevels()) {
            for (Map.Entry<UUID, Long> е : OwnLoading.of((ServerLevel)level).где.entrySet()) {
                ChunkPos кусок = new ChunkPos(е.getValue().longValue());
                level.getChunkSource().addRegionTicket(БУДИЛЬНИК, кусок, радиус, кусок);
                McFriend.LOGGER.info("Своя прогрузка: бужу место Бори {} в {}, кусок {}", е.getKey(), level.dimension().location(), кусок);
            }
        }
    }

    static void держать(BoryaEntity боря) {
        ServerLevel level = (ServerLevel)боря.level();
        ChunkPos здесь = боря.chunkPosition();
        int радиус = Settings.get().ownLoading();
        if (здесь.equals((Object)боря.билетГде) && радиус == боря.билетРадиус) {
            return;
        }
        ServerChunkCache куски = level.getChunkSource();
        куски.addRegionTicket(БИЛЕТ, здесь, радиус, здесь);
        if (боря.билетГде != null) {
            куски.removeRegionTicket(БИЛЕТ, боря.билетГде, боря.билетРадиус, боря.билетГде);
        }
        боря.билетГде = здесь;
        боря.билетРадиус = радиус;
        OwnLoading данные = OwnLoading.of(level);
        данные.где.put(боря.getUUID(), здесь.toLong());
        данные.setDirty();
    }

    static void отпустить(BoryaEntity боря, Entity.RemovalReason почему) {
        ServerLevel level = (ServerLevel)боря.level();
        if (боря.билетГде != null) {
            level.getChunkSource().removeRegionTicket(БИЛЕТ, боря.билетГде, боря.билетРадиус, боря.билетГде);
            боря.билетГде = null;
        }
        if (почему == Entity.RemovalReason.UNLOADED_TO_CHUNK || почему == Entity.RemovalReason.UNLOADED_WITH_PLAYER) {
            return;
        }
        OwnLoading данные = OwnLoading.of(level);
        if (данные.где.remove(боря.getUUID()) != null) {
            данные.setDirty();
        }
    }

    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        CompoundTag все = new CompoundTag();
        for (Map.Entry<UUID, Long> е : this.где.entrySet()) {
            все.putLong(е.getKey().toString(), е.getValue().longValue());
        }
        tag.put("borya", (Tag)все);
        return tag;
    }

    public static OwnLoading load(CompoundTag tag, HolderLookup.Provider registries) {
        OwnLoading данные = new OwnLoading();
        CompoundTag все = tag.getCompound("borya");
        for (String ключ : все.getAllKeys()) {
            try {
                данные.где.put(UUID.fromString(ключ), все.getLong(ключ));
            }
            catch (IllegalArgumentException illegalArgumentException) {}
        }
        return данные;
    }
}

