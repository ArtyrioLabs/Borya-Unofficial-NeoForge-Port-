package net.donila.friend.compat.fabric.fabric.api.client.command.v2;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class FabricClientCommandSource {
    private final CommandSourceStack delegate;
    public FabricClientCommandSource(CommandSourceStack delegate) { this.delegate = delegate; }
    public void sendFeedback(Component msg) { delegate.sendSuccess(() -> msg, false); }
    public void sendError(Component msg) { delegate.sendFailure(msg); }
    public Minecraft getClient() { return Minecraft.getInstance(); }
    public CommandSourceStack delegate() { return delegate; }
}
