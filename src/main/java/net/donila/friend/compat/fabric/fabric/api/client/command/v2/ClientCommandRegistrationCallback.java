package net.donila.friend.compat.fabric.fabric.api.client.command.v2;

import com.mojang.brigadier.CommandDispatcher;
import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.commands.CommandBuildContext;

public interface ClientCommandRegistrationCallback {
    Event<ClientCommandRegistrationCallback> EVENT = new Event<>(l -> (d, r) -> {
        for (var x : l) x.register(d, r);
    });
    void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess);
}
