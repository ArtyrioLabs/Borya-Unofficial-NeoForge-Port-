package net.donila.friend.compat.fabric.fabric.api.event.player;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface UseItemCallback {
    Event<UseItemCallback> EVENT = new Event<>(l -> (p, w, h) -> {
        for (var x : l) {
            InteractionResultHolder<ItemStack> r = x.interact(p, w, h);
            if (r.getResult() != net.minecraft.world.InteractionResult.PASS) return r;
        }
        return InteractionResultHolder.pass(p.getItemInHand(h));
    });
    InteractionResultHolder<ItemStack> interact(Player player, Level world, InteractionHand hand);
}
