package net.donila.friend.compat.fabric.fabric.api.event.player;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.Nullable;

public interface AttackEntityCallback {
    Event<AttackEntityCallback> EVENT = new Event<>(l -> (p, w, h, e, hit) -> {
        for (var x : l) {
            InteractionResult r = x.interact(p, w, h, e, hit);
            if (r != InteractionResult.PASS) return r;
        }
        return InteractionResult.PASS;
    });
    InteractionResult interact(Player player, Level world, InteractionHand hand, Entity entity, @Nullable EntityHitResult hitResult);
}
