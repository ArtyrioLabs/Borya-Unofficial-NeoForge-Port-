/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongArrayList
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  net.minecraft.world.level.saveddata.SavedData
 *  net.minecraft.world.level.saveddata.SavedData.Factory
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.LiquidBlock
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.LongArrayTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.core.HolderLookup.Provider
 */
package net.donila.friend.home;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongArrayTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.HolderLookup;

public final class Placed
extends SavedData {
    private static final String ИМЯ = "mcfriend_placed";
    public static final SavedData.Factory<Placed> FACTORY = new SavedData.Factory<>(Placed::new, Placed::load, null);
    private static final int ПРЕДЕЛ = 16384;
    private final Long2ObjectOpenHashMap<LongOpenHashSet> куски = new Long2ObjectOpenHashMap();
    private static int ставит;
    private final LongOpenHashSet выросло = new LongOpenHashSet();
    private long саженецУбран = Long.MIN_VALUE;
    private long саженецКогда = -1L;
    private final LongArrayList свежиеГде = new LongArrayList();
    private final LongArrayList свежиеКогда = new LongArrayList();
    public static final long ПОМНИТ_СВЕЖЕЕ = 6000L;

    public static void ставитНачал() {
        ++ставит;
    }

    public static void ставитКончил() {
        if (ставит > 0) {
            --ставит;
        }
    }

    public static void сброс() {
        ставит = 0;
    }

    public static Placed of(ServerLevel level) {
        return (Placed)level.getDataStorage().computeIfAbsent(FACTORY, ИМЯ);
    }

    public static void сменился(ServerLevel level, BlockPos pos, BlockState было, BlockState стало) {
        if (было.getBlock() == стало.getBlock()) {
            return;
        }
        Placed отметки = Placed.of(level);
        if (ставит > 0 && !стало.isAir() && !(стало.getBlock() instanceof LiquidBlock)) {
            отметки.отметить(pos);
            отметки.запомнить(pos, level.getGameTime());
            return;
        }
        if (стало.is(BlockTags.LOGS) && отметки.саженецУбран == pos.asLong() && отметки.саженецКогда == level.getGameTime() && отметки.выросло.add(pos.asLong())) {
            отметки.setDirty();
        }
        if (!отметки.выросло.isEmpty() && !стало.is(BlockTags.LOGS) && отметки.выросло.remove(pos.asLong())) {
            отметки.setDirty();
        }
        if (!отметки.есть(pos)) {
            return;
        }
        if (было.is(BlockTags.SAPLINGS) && стало.isAir()) {
            отметки.саженецУбран = pos.asLong();
            отметки.саженецКогда = level.getGameTime();
        }
        if (было.is(BlockTags.SAPLINGS) && стало.is(BlockTags.LOGS) && отметки.выросло.add(pos.asLong())) {
            отметки.setDirty();
        }
        if (!(стало.isAir() || стало.getBlock() instanceof LiquidBlock || было.getCollisionShape((BlockGetter)level, pos).isEmpty() || стало.getCollisionShape((BlockGetter)level, pos).isEmpty())) {
            return;
        }
        отметки.снять(pos);
    }

    public boolean есть(BlockPos pos) {
        LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(ChunkPos.asLong((int)(pos.getX() >> 4), (int)(pos.getZ() >> 4)));
        return клетки != null && клетки.contains(pos.asLong());
    }

    public boolean выросло(BlockPos pos) {
        return this.выросло.contains(pos.asLong());
    }

    void запомнить(BlockPos pos, long когда) {
        int старых;
        this.свежиеГде.add(pos.asLong());
        this.свежиеКогда.add(когда);
        for (старых = 0; старых < this.свежиеКогда.size() && когда - this.свежиеКогда.getLong(старых) > 6000L; ++старых) {
        }
        if (старых > 0) {
            this.свежиеГде.removeElements(0, старых);
            this.свежиеКогда.removeElements(0, старых);
        }
    }

    public List<BlockPos> свежие(BlockPos центр, int радиус, long сЧего) {
        ArrayList<BlockPos> найдено = new ArrayList<BlockPos>();
        for (int i = 0; i < this.свежиеГде.size(); ++i) {
            BlockPos p;
            if (this.свежиеКогда.getLong(i) < сЧего || Math.abs((p = BlockPos.of((long)this.свежиеГде.getLong(i))).getX() - центр.getX()) > радиус || Math.abs(p.getY() - центр.getY()) > радиус || Math.abs(p.getZ() - центр.getZ()) > радиус) continue;
            найдено.add(p);
        }
        return найдено;
    }

    public boolean естьРядом(BlockPos центр, int радиус) {
        for (int dx = -радиус; dx <= радиус; ++dx) {
            for (int dz = -радиус; dz <= радиус; ++dz) {
                int z;
                int x = центр.getX() + dx;
                LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(ChunkPos.asLong((int)(x >> 4), (int)((z = центр.getZ() + dz) >> 4)));
                if (клетки == null) continue;
                for (int dy = -радиус; dy <= радиус; ++dy) {
                    if (!клетки.contains(BlockPos.asLong((int)x, (int)(центр.getY() + dy), (int)z))) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public void отметить(BlockPos pos) {
        long кусок = ChunkPos.asLong((int)(pos.getX() >> 4), (int)(pos.getZ() >> 4));
        if (((LongOpenHashSet)this.куски.computeIfAbsent(кусок, к -> new LongOpenHashSet())).add(pos.asLong())) {
            this.setDirty();
        }
    }

    public void снять(BlockPos pos) {
        long кусок = ChunkPos.asLong((int)(pos.getX() >> 4), (int)(pos.getZ() >> 4));
        LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(кусок);
        if (клетки != null && клетки.remove(pos.asLong())) {
            if (клетки.isEmpty()) {
                this.куски.remove(кусок);
            }
            this.setDirty();
        }
    }

    public long[] рядом(BlockPos центр, int радиус) {
        LongArrayList найдено = new LongArrayList();
        int кx0 = центр.getX() - радиус >> 4;
        int кx1 = центр.getX() + радиус >> 4;
        int кz0 = центр.getZ() - радиус >> 4;
        int кz1 = центр.getZ() + радиус >> 4;
        for (int кx = кx0; кx <= кx1; ++кx) {
            for (int кz = кz0; кz <= кz1; ++кz) {
                LongOpenHashSet клетки = (LongOpenHashSet)this.куски.get(ChunkPos.asLong((int)кx, (int)кz));
                if (клетки == null) continue;
                LongIterator longIterator = клетки.iterator();
                while (longIterator.hasNext()) {
                    long к = (Long)longIterator.next();
                    if (Math.abs(BlockPos.getX((long)к) - центр.getX()) > радиус || Math.abs(BlockPos.getY((long)к) - центр.getY()) > радиус || Math.abs(BlockPos.getZ((long)к) - центр.getZ()) > радиус) continue;
                    найдено.add(к);
                    if (найдено.size() < 16384) continue;
                    return найдено.toLongArray();
                }
            }
        }
        return найдено.toLongArray();
    }

    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag список = new ListTag();
        for (LongOpenHashSet клетки : this.куски.values()) {
            список.add(new LongArrayTag(клетки.toLongArray()));
        }
        tag.put("cells", (Tag)список);
        tag.put("grown", (Tag)new LongArrayTag(this.выросло.toLongArray()));
        return tag;
    }

    public static Placed load(CompoundTag tag, HolderLookup.Provider registries) {
        Placed отметки = new Placed();
        ListTag список = tag.getList("cells", 12);
        for (int i = 0; i < список.size(); ++i) {
            long[] lArray = ((LongArrayTag)список.get(i)).getAsLongArray();
            int n = lArray.length;
            for (int j = 0; j < n; ++j) {
                long к = lArray[j];
                отметки.отметить(BlockPos.of((long)к));
            }
        }
        for (long к : tag.getLongArray("grown")) {
            отметки.выросло.add(к);
        }
        return отметки;
    }
}

