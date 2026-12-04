package net.donila.friend.compat.fabric.fabric.api.command.v2;

import com.mojang.brigadier.CommandDispatcher;
import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public interface CommandRegistrationCallback {
    Event<CommandRegistrationCallback> EVENT = new Event<>(l -> (d, r, e) -> {
        for (var x : l) x.register(d, r, e);
    });
    void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext registryAccess, Commands.CommandSelection environment);
}
