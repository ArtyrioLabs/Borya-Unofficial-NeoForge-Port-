/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Difficulty
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.NaturalSpawner
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 */
package net.donila.friend.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.mind.Settings;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class ЗлыеВокругБори {
    private static final double ИГРОК_БЛИЗКО = 128.0;
    private static final int КУСКОВ_НА_ПРЕДЕЛ = 289;
    private static final Map<ServerLevel, List<Vec3>> ГДЕ = new WeakHashMap<ServerLevel, List<Vec3>>();
    public static long дал;

    private ЗлыеВокругБори() {
    }

    public static double ближе(double игроку, Level мир, double x, double y, double z) {
        List<Vec3> бори = мир instanceof ServerLevel с ? ГДЕ.get(с) : null;
        if (бори == null) {
            return игроку;
        }
        double d = игроку;
        for (Vec3 б : бори) {
            d = Math.min(d, б.distanceToSqr(x, y, z));
        }
        return d;
    }

    public static void тик(ServerLevel мир) {
        List<? extends BoryaEntity> бори = мир.getEntities(ModEntities.BORYA, б -> б.isAlive());
        if (бори.isEmpty()) {
            ГДЕ.remove(мир);
            return;
        }
        ArrayList<Vec3> где = new ArrayList<Vec3>(бори.size());
        for (BoryaEntity б2 : бори) {
            где.add(б2.position());
        }
        ГДЕ.put(мир, где);
        if (!мир.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING) || мир.getDifficulty() == Difficulty.PEACEFUL || !мир.getServer().isSpawningMonsters()) {
            return;
        }
        Set<Long> куски = ЗлыеВокругБори.куски(мир, бори);
        if (куски.isEmpty()) {
            return;
        }
        int предел = MobCategory.MONSTER.getMaxInstancesPerChunk() * куски.size() / 289;
        int[] злых = new int[]{ЗлыеВокругБори.злых(мир, куски)};
        if (злых[0] >= предел) {
            return;
        }
        ArrayList<Long> порядок = new ArrayList<Long>(куски);
        Collections.shuffle(порядок, new Random(мир.random.nextLong()));
        Iterator iterator = порядок.iterator();
        while (iterator.hasNext()) {
            long к = (Long)iterator.next();
            if (злых[0] >= предел) break;
            LevelChunk кусок = мир.getChunkSource().getChunkNow(ChunkPos.getX((long)к), ChunkPos.getZ((long)к));
            if (кусок == null) continue;
            NaturalSpawner.spawnCategoryForChunk((MobCategory)MobCategory.MONSTER, (ServerLevel)мир, (LevelChunk)кусок, (тип, место, ч) -> злых[0] < предел, (моб, ч) -> {
                злых[0] = злых[0] + 1;
                ++дал;
            });
        }
    }

    public static Set<Long> куски(ServerLevel мир, List<? extends BoryaEntity> бори) {
        int радиус = Math.max(0, Settings.get().ownLoading() - 2);
        LinkedHashSet<Long> куски = new LinkedHashSet<Long>();
        for (BoryaEntity boryaEntity : бори) {
            ChunkPos ц = boryaEntity.chunkPosition();
            for (int dx = -радиус; dx <= радиус; ++dx) {
                for (int dz = -радиус; dz <= радиус; ++dz) {
                    ChunkPos к = new ChunkPos(ц.x + dx, ц.z + dz);
                    if (ЗлыеВокругБори.игрокБлизко(мир, к) || !мир.isNaturalSpawningAllowed(к) || !мир.getWorldBorder().isWithinBounds(к)) continue;
                    куски.add(к.toLong());
                }
            }
        }
        return куски;
    }

    private static boolean игрокБлизко(ServerLevel мир, ChunkPos к) {
        double x = к.getMiddleBlockX();
        double z = к.getMiddleBlockZ();
        for (ServerPlayer игрок : мир.players()) {
            double dx = x - игрок.getX();
            double dz = z - игрок.getZ();
            if (игрок.isSpectator() || !(dx * dx + dz * dz < 16384.0)) continue;
            return true;
        }
        return false;
    }

    public static int злых(ServerLevel мир, Set<Long> куски) {
        int x0 = Integer.MAX_VALUE;
        int z0 = Integer.MAX_VALUE;
        int x1 = Integer.MIN_VALUE;
        int z1 = Integer.MIN_VALUE;
        for (long к : куски) {
            x0 = Math.min(x0, ChunkPos.getX((long)к));
            z0 = Math.min(z0, ChunkPos.getZ((long)к));
            x1 = Math.max(x1, ChunkPos.getX((long)к));
            z1 = Math.max(z1, ChunkPos.getZ((long)к));
        }
        AABB рамка = new AABB((double)x0 * 16.0, (double)мир.getMinBuildHeight(), (double)z0 * 16.0, (double)(x1 + 1) * 16.0, (double)мир.getMaxBuildHeight(), (double)(z1 + 1) * 16.0);
        return мир.getEntitiesOfClass(Mob.class, рамка, м -> м.getType().getCategory() == MobCategory.MONSTER && !м.isPersistenceRequired() && !м.requiresCustomPersistence() && куски.contains(ChunkPos.asLong((BlockPos)м.blockPosition()))).size();
    }
}

