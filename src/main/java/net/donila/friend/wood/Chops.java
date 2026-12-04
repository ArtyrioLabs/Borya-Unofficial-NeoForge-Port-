/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
 *  net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerWorldEvents
 *  net.donila.friend.compat.fabric.fabric.api.event.player.PlayerBlockBreakEvents
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData.Factory
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.core.HolderLookup.Provider
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.wood;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.donila.friend.wood.Axes;
import net.donila.friend.wood.Trees;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.donila.friend.compat.fabric.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;

public final class Chops {
    static final int ПОМНИТ = 5;
    public static final long ПЕРЕРЫВ = 600L;
    private static volatile Помнит сейчас = new Помнит();

    private Chops() {
    }

    public static void register() {
        ServerWorldEvents.LOAD.register((сервер, мир) -> {
            if (мир.dimension() == Level.OVERWORLD) {
                сейчас = Помнит.of(мир);
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(сервер -> {
            сейчас = new Помнит();
        });
        PlayerBlockBreakEvents.AFTER.register((мир, игрок, где, что, блок) -> {
            ServerLevel сервер;
            ServerPlayer кто;
            block5: {
                block4: {
                    if (!(игрок instanceof ServerPlayer)) break block4;
                    кто = (ServerPlayer)игрок;
                    if (!(мир instanceof ServerLevel)) break block4;
                    сервер = (ServerLevel)мир;
                    if (Trees.бревно(что)) break block5;
                }
                return;
            }
            if (!Chops.листваРядом(сервер, где)) {
                return;
            }
            Помнит.of(сервер).рубка(кто.getUUID(), new Рубка(сервер.getGameTime(), где.immutable(), что.getBlock(), Axes.ступень(кто.getMainHandItem())));
        });
    }

    static boolean листваРядом(ServerLevel мир, BlockPos где) {
        for (BlockPos p : BlockPos.betweenClosed((BlockPos)где.offset(-2, -1, -2), (BlockPos)где.offset(2, 3, 2))) {
            if (!Trees.живаяЛиства(мир.getBlockState(p))) continue;
            return true;
        }
        return false;
    }

    public static Set<Block> породы(ServerLevel мир, UUID кто) {
        Object object;
        LinkedHashSet<Block> породы = new LinkedHashSet<Block>(Помнит.of(мир).породы(кто));
        if (кто != null && (object = мир.getPlayerByUUID(кто)) instanceof ServerPlayer) {
            ServerPlayer игрок = (ServerPlayer)object;
            for (ItemStack s : игрок.getInventory().items) {
                Item class_17922;
                if (!s.is(ItemTags.LOGS) || !((class_17922 = s.getItem()) instanceof BlockItem)) continue;
                BlockItem б = (BlockItem)class_17922;
                породы.add(б.getBlock());
            }
        }
        return породы;
    }

    public static long серия(UUID кто) {
        return сейчас.серия(кто);
    }

    public static void забыть(UUID кто) {
        сейчас.забыть(кто);
    }

    public static void рубил(ServerPlayer кто, BlockPos где, Block порода, int топор) {
        Помнит.of(кто.serverLevel()).рубка(кто.getUUID(), new Рубка(кто.serverLevel().getGameTime(), где.immutable(), порода, топор));
    }

    public static Рубка последняя(UUID кто) {
        return сейчас.последняя(кто);
    }

    public static final class Помнит
    extends SavedData {
        static final SavedData.Factory<Помнит> FACTORY = new SavedData.Factory<>(Помнит::new, Помнит::load, null);
        static final String ИМЯ = "mcfriend_chops";
        private final Map<UUID, Deque<ResourceLocation>> породы = new HashMap<UUID, Deque<ResourceLocation>>();
        private final Map<UUID, Deque<Рубка>> рубки = new HashMap<UUID, Deque<Рубка>>();
        private final Map<UUID, Long> серии = new HashMap<UUID, Long>();
        static final String РУБКИ = "рубки";
        static final String СЕРИИ = "серии";

        public static Помнит of(ServerLevel мир) {
            return (Помнит)мир.getServer().overworld().getDataStorage().computeIfAbsent(FACTORY, ИМЯ);
        }

        void рубка(UUID кто, Рубка р) {
            Deque мои = this.рубки.computeIfAbsent(кто, к -> new ArrayDeque());
            if (мои.isEmpty() || р.когда() - ((Рубка)мои.peekFirst()).когда() > 600L) {
                this.серии.put(кто, р.когда());
            }
            мои.addFirst(р);
            while (мои.size() > 40) {
                мои.removeLast();
            }
            this.срубил(кто, р.порода());
            this.setDirty();
        }

        Рубка последняя(UUID кто) {
            Deque<Рубка> мои = this.рубки.get(кто);
            return мои == null || мои.isEmpty() ? null : мои.peekFirst();
        }

        long серия(UUID кто) {
            return this.серии.getOrDefault(кто, -1L);
        }

        void забыть(UUID кто) {
            boolean было = this.рубки.remove(кто) != null;
            if (было |= this.серии.remove(кто) != null) {
                this.setDirty();
            }
        }

        void срубил(UUID кто, Block порода) {
            Deque мои;
            ResourceLocation имя = BuiltInRegistries.BLOCK.getKey(порода);
            if (имя.equals((мои = this.породы.computeIfAbsent(кто, к -> new ArrayDeque())).peekFirst())) {
                return;
            }
            мои.remove(имя);
            мои.addFirst(имя);
            while (мои.size() > 5) {
                мои.removeLast();
            }
            this.setDirty();
        }

        public List<Block> породы(UUID кто) {
            ArrayList<Block> всё = new ArrayList<Block>();
            for (ResourceLocation имя : this.породы.getOrDefault(кто, new ArrayDeque<>())) {
                BuiltInRegistries.BLOCK.getOptional(имя).ifPresent(всё::add);
            }
            return всё;
        }

        public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            for (Map.Entry<UUID, Deque<ResourceLocation>> entry : this.породы.entrySet()) {
                ListTag class_24992 = new ListTag();
                for (ResourceLocation имя : entry.getValue()) {
                    class_24992.add(StringTag.valueOf((String)имя.toString()));
                }
                tag.put(entry.getKey().toString(), (Tag)class_24992);
            }
            CompoundTag рубки = new CompoundTag();
            for (Map.Entry<UUID, Deque<Рубка>> entry : this.рубки.entrySet()) {
                ListTag список = new ListTag();
                for (Рубка р : entry.getValue()) {
                    CompoundTag одна = new CompoundTag();
                    одна.putLong("когда", р.когда());
                    одна.putLong("где", р.где().asLong());
                    одна.putString("порода", BuiltInRegistries.BLOCK.getKey(р.порода()).toString());
                    одна.putInt("топор", р.топор());
                    список.add(одна);
                }
                рубки.put(entry.getKey().toString(), (Tag)список);
            }
            tag.put(РУБКИ, (Tag)рубки);
            CompoundTag серииTag = new CompoundTag();
            this.серии.forEach((кто, с) -> серииTag.putLong(кто.toString(), с.longValue()));
            tag.put(СЕРИИ, (Tag)серииTag);
            return tag;
        }

        public static Помнит load(CompoundTag tag, HolderLookup.Provider registries) {
            ResourceLocation имя;
            Помнит п = new Помнит();
            CompoundTag рубки = tag.getCompound(РУБКИ);
            for (String кто : рубки.getAllKeys()) {
                try {
                    ArrayDeque<Рубка> мои = new ArrayDeque<Рубка>();
                    for (Tag т : рубки.getList(кто, 10)) {
                        CompoundTag одна = (CompoundTag)т;
                        имя = ResourceLocation.tryParse((String)одна.getString("порода"));
                        Block порода = имя == null ? null : (Block)BuiltInRegistries.BLOCK.getOptional(имя).orElse(null);
                        if (порода == null) continue;
                        мои.addLast(new Рубка(одна.getLong("когда"), BlockPos.of((long)одна.getLong("где")), порода, одна.getInt("топор")));
                    }
                    п.рубки.put(UUID.fromString(кто), мои);
                }
                catch (IllegalArgumentException мои) {}
            }
            CompoundTag серии = tag.getCompound(СЕРИИ);
            for (String кто : серии.getAllKeys()) {
                try {
                    п.серии.put(UUID.fromString(кто), серии.getLong(кто));
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            for (String кто : tag.getAllKeys()) {
                try {
                    ArrayDeque<ResourceLocation> мои = new ArrayDeque<ResourceLocation>();
                    for (Tag т : tag.getList(кто, 8)) {
                        имя = ResourceLocation.tryParse((String)т.getAsString());
                        if (имя == null) continue;
                        мои.addLast(имя);
                    }
                    п.породы.put(UUID.fromString(кто), мои);
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            return п;
        }
    }

    public record Рубка(long когда, BlockPos где, Block порода, int топор) {
    }
}

