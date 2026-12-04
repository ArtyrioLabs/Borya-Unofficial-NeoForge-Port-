/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerEntityEvents
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LightningBolt
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData.Factory
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.core.HolderLookup.Provider
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.task;

import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.talk.Lines;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.MinecraftServer;

public final class Уход
extends SavedData {
    public static final boolean ВКЛЮЧЁН = true;
    static final int ЧАСТИЦ = 320;
    private static final String ИМЯ = "mcfriend_borya_left";
    private static final SavedData.Factory<Уход> FACTORY = new SavedData.Factory<>(Уход::new, Уход::load, null);
    private boolean ушёл;

    private Уход() {
    }

    private static Уход load(CompoundTag тег, HolderLookup.Provider реестры) {
        Уход у = new Уход();
        у.ушёл = тег.getBoolean("ушёл");
        return у;
    }

    public CompoundTag save(CompoundTag тег, HolderLookup.Provider реестры) {
        тег.putBoolean("ушёл", this.ушёл);
        return тег;
    }

    private static Уход of(MinecraftServer сервер) {
        return (Уход)сервер.overworld().getDataStorage().computeIfAbsent(FACTORY, ИМЯ);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean ушёл(Level мир) {
        if (!(мир instanceof ServerLevel)) return false;
        ServerLevel с = (ServerLevel)мир;
        if (!Уход.of((MinecraftServer)с.getServer()).ушёл) return false;
        return true;
    }

    public static void забытьДляПроверки(ServerLevel мир) {
        Уход у = Уход.of(мир.getServer());
        у.ушёл = false;
        у.setDirty();
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((сущность, мир) -> {
            if (сущность instanceof BoryaEntity && Уход.ушёл((Level)мир)) {
                McFriend.LOGGER.info("Боря: он ушёл из этого мира навсегда — не появляется");
                сущность.discard();
            }
        });
    }

    static void предупредить(BoryaEntity who, Player ты) {
        McFriend.LOGGER.info("Боря: замуровал — ты снова заложил проход: предупреждаю");
        who.bubble().замолчать();
        if (ты != null) {
            who.ворчать(Lines.ЗАМУРОВАН_ПРЕДУПРЕЖДАЮ, Set.of(), ты);
            ты.sendSystemMessage((Component)Component.translatable((String)"mcfriend.walled.warn").withStyle(ChatFormatting.RED));
        } else {
            who.ворчатьНеГлядя(Lines.ЗАМУРОВАН_ПРЕДУПРЕЖДАЮ);
        }
    }

    static void сказатьПрощай(BoryaEntity who, Player ты) {
        who.bubble().замолчать();
        if (ты != null) {
            who.ворчать(Lines.ЗАМУРОВАН_УХОЖУ, Set.of(), ты);
        } else {
            who.ворчатьНеГлядя(Lines.ЗАМУРОВАН_УХОЖУ);
        }
    }

    static void уйти(BoryaEntity who, ServerLevel мир) {
        if (who.isRemoved()) {
            return;
        }
        Vec3 где = who.position();
        мир.sendParticles((ParticleOptions)ParticleTypes.PORTAL, где.x, где.y + (double)who.getBbHeight() * 0.5, где.z, 320, 0.6, (double)who.getBbHeight() * 0.5, 0.6, 0.8);
        мир.playSound(null, где.x, где.y, где.z, SoundEvents.ENDERMAN_TELEPORT, SoundSource.NEUTRAL, 1.0f, 1.0f);
        LightningBolt молния = (LightningBolt)EntityType.LIGHTNING_BOLT.create((Level)мир);
        if (молния != null) {
            молния.moveTo(где.x, где.y, где.z);
            мир.addFreshEntity((Entity)молния);
        }
        for (ServerPlayer игрок : мир.getServer().getPlayerList().getPlayers()) {
            игрок.sendSystemMessage((Component)Component.translatable((String)"mcfriend.walled.left").withStyle(ChatFormatting.RED));
        }
        Уход у = Уход.of(мир.getServer());
        у.ушёл = true;
        у.setDirty();
        McFriend.LOGGER.info("Боря: ушёл из этого мира навсегда, у {} {} {}", Math.round(где.x), Math.round(где.y), Math.round(где.z));
        who.discard();
    }
}

