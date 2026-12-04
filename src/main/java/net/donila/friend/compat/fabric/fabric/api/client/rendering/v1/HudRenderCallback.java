package net.donila.friend.compat.fabric.fabric.api.client.rendering.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;

public interface HudRenderCallback {
    Event<HudRenderCallback> EVENT = new Event<>(l -> (g, d) -> {
        for (var x : l) x.onHudRender(g, d);
    });
    void onHudRender(GuiGraphics drawContext, DeltaTracker tickCounter);
}
