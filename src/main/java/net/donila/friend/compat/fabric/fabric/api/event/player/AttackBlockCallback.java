package net.donila.friend.compat.fabric.fabric.api.event.player;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface AttackBlockCallback {
    Event<AttackBlockCallback> EVENT = new Event<>(l -> (p, w, h, pos, dir) -> {
        for (var x : l) {
            InteractionResult r = x.interact(p, w, h, pos, dir);
            if (r != InteractionResult.PASS) return r;
        }
        return InteractionResult.PASS;
    });
    InteractionResult interact(Player player, Level world, InteractionHand hand, BlockPos pos, Direction direction);
}
