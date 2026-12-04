/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.block.PointedDripstoneBlock
 */
package net.donila.friend.task;

import net.donila.friend.diary.Where;
import net.donila.friend.move.Terrain;
import net.donila.friend.skills.OpenSkills;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.PointedDripstoneBlock;

public final class Теснота {
    static final int ПРОХОДОВ = 3;
    static final int ПОТОЛОК = 4;
    static final int СТАЛАКТИТ_ВЫШЕ = 12;

    private Теснота() {
    }

    public static boolean узко(Level мир, BlockPos ноги) {
        int проходов = 0;
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                BlockPos к;
                if (dx == 0 && dz == 0 || !Terrain.passable((BlockGetter)мир, к = ноги.offset(dx, 0, dz)) || !Terrain.passable((BlockGetter)мир, к.above()) || ++проходов <= 3) continue;
                return false;
            }
        }
        for (int h = 2; h <= 4; ++h) {
            if (Terrain.passable((BlockGetter)мир, ноги.above(h))) continue;
            return true;
        }
        return false;
    }

    public static boolean подСталактитом(Level мир, BlockPos ноги) {
        for (int h = 2; h <= 12; ++h) {
            BlockState что = мир.getBlockState(ноги.above(h));
            if (что.isAir()) continue;
            return что.is(Blocks.POINTED_DRIPSTONE) && что.getValue((Property)PointedDripstoneBlock.TIP_DIRECTION) == Direction.DOWN;
        }
        return false;
    }

    public static boolean подЗемлёй(Level мир, BlockPos ноги) {
        ServerLevel сервер;
        if (!OpenSkills.шахта()) {
            return false;
        }
        return мир instanceof ServerLevel && Where.подЗемлёй(сервер = (ServerLevel)мир, ноги);
    }
}

