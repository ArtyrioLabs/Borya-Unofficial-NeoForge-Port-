/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongArrayList
 *  it.unimi.dsi.fastutil.longs.LongCollection
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Registry
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.DataLayer
 *  net.minecraft.world.level.chunk.LevelChunkSection
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.level.lighting.LevelLightEngine
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.core.SectionPos
 *  net.minecraft.world.level.ColorResolver
 *  net.minecraft.core.registries.Registries
 */
package net.donila.friend.client.okno;

import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.donila.friend.client.okno.ОкноБориScreen;
import net.donila.friend.okno.ОкноБориМир;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.core.registries.Registries;

@Environment(value=EnvType.CLIENT)
public final class МирКопия
implements BlockAndTintGetter {
    public static final МирКопия ОН = new МирКопия();
    private final Long2ObjectOpenHashMap<Кусок> куски = new Long2ObjectOpenHashMap();
    final LongOpenHashSet грязные = new LongOpenHashSet();
    final LongArrayList убранные = new LongArrayList();
    private final Long2IntOpenHashMap верхи = new Long2IntOpenHashMap();
    private int боря = -1;
    private long последнийГде = Long.MIN_VALUE;
    private Кусок последний;

    private МирКопия() {
    }

    static void принять(ОкноБориМир м) {
        Minecraft игра = Minecraft.getInstance();
        if (игра.level == null || !(игра.screen instanceof ОкноБориScreen)) {
            return;
        }
        ОН.взять(м, (Registry<Biome>)игра.level.registryAccess().registryOrThrow(Registries.BIOME));
    }

    void взять(ОкноБориМир м, Registry<Biome> места) {
        if (м.боря() != this.боря) {
            this.очистить();
            this.боря = м.боря();
        }
        for (long где : м.убрать()) {
            if (this.куски.remove(где) == null) continue;
            this.убранные.add(где);
            this.грязные.remove(где);
            this.соседи(где);
        }
        for (ОкноБориМир.Кусок к : м.куски()) {
            LevelChunkSection секция = new LevelChunkSection(места);
            try {
                секция.read(new FriendlyByteBuf(Unpooled.wrappedBuffer((byte[])к.блоки())));
            }
            catch (RuntimeException e) {
                continue;
            }
            this.куски.put(к.где(), new Кусок(секция, МирКопия.слой(к.небо()), МирКопия.слой(к.свет())));
            this.грязные.add(к.где());
            this.соседи(к.где());
        }
        this.последнийГде = Long.MIN_VALUE;
        this.последний = null;
        this.верхи.clear();
    }

    private void соседи(long где) {
        for (Direction d : Direction.values()) {
            long сосед = SectionPos.offset((long)где, (Direction)d);
            if (!this.куски.containsKey(сосед)) continue;
            this.грязные.add(сосед);
        }
    }

    private static DataLayer слой(byte[] б) {
        return б.length == 2048 ? new DataLayer(б) : new DataLayer(б.length > 0 ? б[0] & 0xF : 0);
    }

    void очистить() {
        this.убранные.addAll((LongCollection)this.куски.keySet());
        this.куски.clear();
        this.грязные.clear();
        this.боря = -1;
        this.верхи.clear();
        this.последнийГде = Long.MIN_VALUE;
        this.последний = null;
    }

    boolean есть(long где) {
        return this.куски.containsKey(где);
    }

    LevelChunkSection секция(long где) {
        Кусок к = (Кусок)this.куски.get(где);
        return к == null ? null : к.блоки;
    }

    private Кусок кусок(int x, int y, int z) {
        long где = SectionPos.asLong((int)(x >> 4), (int)(y >> 4), (int)(z >> 4));
        if (где != this.последнийГде) {
            this.последний = (Кусок)this.куски.get(где);
            this.последнийГде = где;
        }
        return this.последний;
    }

    int верх(int x, int z) {
        long ключ = (long)x << 32 ^ (long)z & 0xFFFFFFFFL;
        if (this.верхи.containsKey(ключ)) {
            return this.верхи.get(ключ);
        }
        int sx = x >> 4;
        int sz = z >> 4;
        int низ = Integer.MAX_VALUE;
        int верх = Integer.MIN_VALUE;
        LongIterator longIterator = this.куски.keySet().iterator();
        while (longIterator.hasNext()) {
            long где = (Long)longIterator.next();
            if (SectionPos.x((long)где) != sx || SectionPos.z((long)где) != sz) continue;
            низ = Math.min(низ, SectionPos.y((long)где));
            верх = Math.max(верх, SectionPos.y((long)где));
        }
        int ответ = низ == Integer.MAX_VALUE ? Integer.MIN_VALUE : низ << 4;
        block1: for (int sy = верх; sy >= низ && низ != Integer.MAX_VALUE; --sy) {
            Кусок к = (Кусок)this.куски.get(SectionPos.asLong((int)sx, (int)sy, (int)sz));
            if (к == null) continue;
            for (int ly = 15; ly >= 0; --ly) {
                BlockState блок = к.блоки.getBlockState(x & 0xF, ly, z & 0xF);
                if (!блок.blocksMotion() && блок.getFluidState().isEmpty()) continue;
                ответ = (sy << 4) + ly + 1;
                break block1;
            }
        }
        this.верхи.put(ключ, ответ);
        return ответ;
    }

    Biome место(int x, int y, int z) {
        Кусок к = this.кусок(x, y, z);
        return к == null ? null : (Biome)к.блоки.getNoiseBiome((x & 0xF) >> 2, (y & 0xF) >> 2, (z & 0xF) >> 2).value();
    }

    public boolean есть(BlockPos p) {
        return this.кусок(p.getX(), p.getY(), p.getZ()) != null;
    }

    public BlockState getBlockState(BlockPos p) {
        Кусок к = this.кусок(p.getX(), p.getY(), p.getZ());
        return к == null ? Blocks.AIR.defaultBlockState() : к.блоки.getBlockState(p.getX() & 0xF, p.getY() & 0xF, p.getZ() & 0xF);
    }

    public FluidState getFluidState(BlockPos p) {
        return this.getBlockState(p).getFluidState();
    }

    public BlockEntity getBlockEntity(BlockPos p) {
        return null;
    }

    public int getHeight() {
        return 4096;
    }

    public int getMinBuildHeight() {
        return -2048;
    }

    public float getShade(Direction d, boolean тень) {
        if (!тень) {
            return 1.0f;
        }
        return switch (d) {
            default -> throw new MatchException(null, null);
            case Direction.DOWN -> 0.5f;
            case Direction.UP -> 1.0f;
            case Direction.NORTH, Direction.SOUTH -> 0.8f;
            case Direction.WEST, Direction.EAST -> 0.6f;
        };
    }

    public LevelLightEngine getLightEngine() {
        Minecraft игра = Minecraft.getInstance();
        return игра.level != null ? игра.level.getLightEngine() : null;
    }

    public int getBrightness(LightLayer слой, BlockPos p) {
        Кусок к = this.кусок(p.getX(), p.getY(), p.getZ());
        if (к == null) {
            return слой == LightLayer.SKY ? 15 : 0;
        }
        return (слой == LightLayer.SKY ? к.небо : к.свет).get(p.getX() & 0xF, p.getY() & 0xF, p.getZ() & 0xF);
    }

    public int getRawBrightness(BlockPos p, int темнее) {
        return Math.max(this.getBrightness(LightLayer.BLOCK, p), this.getBrightness(LightLayer.SKY, p) - темнее);
    }

    public int getBlockTint(BlockPos p, ColorResolver цвет) {
        int r = 0;
        int g = 0;
        int b = 0;
        int n = 0;
        for (int dx = -2; dx <= 2; ++dx) {
            for (int dz = -2; dz <= 2; ++dz) {
                Biome место = this.место(p.getX() + dx, p.getY(), p.getZ() + dz);
                if (место == null) continue;
                int c = цвет.getColor(место, (double)(p.getX() + dx), (double)(p.getZ() + dz));
                r += c >> 16 & 0xFF;
                g += c >> 8 & 0xFF;
                b += c & 0xFF;
                ++n;
            }
        }
        if (n == 0) {
            return 0xFFFFFF;
        }
        return r / n << 16 | g / n << 8 | b / n;
    }

    @Environment(value=EnvType.CLIENT)
    private record Кусок(LevelChunkSection блоки, DataLayer небо, DataLayer свет) {
    }
}

