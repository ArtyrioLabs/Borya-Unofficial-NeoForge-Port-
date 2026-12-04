/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.client.server.IntegratedServer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.client.gui.components.MultiLineEditBox
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.client;

import java.util.List;
import java.util.Objects;
import net.donila.friend.McFriend;
import net.donila.friend.debug.Отметка;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.server.MinecraftServer;

@Environment(value=EnvType.CLIENT)
public final class MarkScreen
extends Screen {
    private static final int ШИРИНА = 360;
    private static final int ВЫСОТА = 80;
    private final int номер;
    private MultiLineEditBox поле;
    private String набрано = "";

    private MarkScreen(int номер) {
        super((Component)Component.translatable((String)"mcfriend.mark.title"));
        this.номер = номер;
    }

    public static void открыть(Minecraft игра) {
        int номер = Отметка.следующая();
        McFriend.LOGGER.info("ОТМЕТКА {} | ==== нажал клавишу, {} ====", (Object)номер, (Object)игра.fpsString);
        IntegratedServer сервер = игра.getSingleplayerServer();
        if (сервер != null) {
            сервер.execute(() -> Отметка.снимок((MinecraftServer)сервер, номер));
        }
        игра.setScreen((Screen)new MarkScreen(номер));
    }

    protected void init() {
        if (this.поле != null) {
            this.набрано = this.поле.getValue();
        }
        int ширина = Math.min(360, this.width - 40);
        int слева = (this.width - ширина) / 2;
        int сверху = this.height / 2 - 40;
        this.поле = new MultiLineEditBox(this.font, слева, сверху, ширина, 80, (Component)Component.empty(), this.title);
        this.поле.setCharacterLimit(2000);
        this.поле.setValue(this.набрано);
        this.addRenderableWidget(this.поле);
        this.setInitialFocus(this.поле);
        this.addRenderableWidget(Button.builder((Component)Component.translatable((String)"mcfriend.mark.save"), кнопка -> this.onClose()).bounds(this.width / 2 - 60, сверху + 80 + 8, 120, 20).build());
    }

    public boolean keyPressed(int клавиша, int код, int моды) {
        if (!(клавиша != 257 && клавиша != 335 || Screen.hasShiftDown())) {
            this.onClose();
            return true;
        }
        return super.keyPressed(клавиша, код, моды);
    }

    public void onClose() {
        Отметка.текст(this.номер, this.поле.getValue());
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.displayClientMessage((Component)Component.translatable((String)"mcfriend.mark.saved", (Object[])new Object[]{this.номер}), false);
        }
        super.onClose();
    }

    public void render(GuiGraphics холст, int x, int y, float доля) {
        super.render(холст, x, y, доля);
        int сверху = this.поле.getY();
        List<FormattedCharSequence> строки = this.font.split((FormattedText)Component.translatable((String)"mcfriend.mark.hint"), Math.min(360, this.width - 40));
        int n = строки.size();
        Objects.requireNonNull(this.font);
        int где = сверху - 8 - n * (9 + 1);
        int n2 = this.width / 2;
        Objects.requireNonNull(this.font);
        холст.drawCenteredString(this.font, this.title, n2, где - 9 - 6, 0xFFFFFF);
        for (FormattedCharSequence строка : строки) {
            холст.drawCenteredString(this.font, строка, this.width / 2, где, 0xC0C0C0);
            Objects.requireNonNull(this.font);
            где += 9 + 1;
        }
    }
}

