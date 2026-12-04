package net.donila.friend.compat.fabric.fabric.api.event.player;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public final class PlayerBlockBreakEvents {
    @FunctionalInterface public interface Before {
        boolean beforeBlockBreak(Level world, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity);
    }
    @FunctionalInterface public interface After {
        void afterBlockBreak(Level world, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity);
    }
    public static final Event<Before> BEFORE = new Event<>(l -> (w, p, pos, s, be) -> {
        for (var x : l) if (!x.beforeBlockBreak(w, p, pos, s, be)) return false;
        return true;
    });
    public static final Event<After> AFTER = new Event<>(l -> (w, p, pos, s, be) -> {
        for (var x : l) x.afterBlockBreak(w, p, pos, s, be);
    });
}
