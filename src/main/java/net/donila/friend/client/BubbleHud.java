/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.Util
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 */
package net.donila.friend.client;

import java.util.List;
import java.util.Objects;
import net.donila.friend.client.mixin.GuiTexts;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Speaks;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.Util;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

@Environment(value=EnvType.CLIENT)
public final class BubbleHud {
    private static Где где = Где.НАД_ИНВЕНТАРЁМ;
    private static final double ДАЛЕКО = 24.0;
    private static final double МИМО = 40.0;
    private static final int НАД_НИЗОМ = 62;
    private static final int ШИРИНА = 220;
    private static final int БЕЛЫЙ = -1;
    private static final int ФОН = Integer.MIN_VALUE;
    private static double поднята;
    private static long поднятаВ;

    private BubbleHud() {
    }

    public static Где где() {
        return где;
    }

    public static void где(Где выбор) {
        где = выбор;
    }

    public static boolean надГоловой() {
        return где != Где.НАД_ИНВЕНТАРЁМ;
    }

    public static void draw(GuiGraphics холст) {
        Minecraft игра = Minecraft.getInstance();
        if (игра.player == null || игра.level == null || игра.options.hideGui) {
            return;
        }
        Entity говорящий = BubbleHud.найти((Player)игра.player);
        if (говорящий == null) {
            return;
        }
        Font шрифт = игра.font;
        String текст = ((Speaks)говорящий).bubble().текст();
        List строки = шрифт.split((FormattedText)Component.literal((String)текст), 220);
        if (строки.isEmpty()) {
            return;
        }
        int середина = холст.guiWidth() / 2;
        int n = холст.guiHeight() - 62;
        int n2 = холст.guiHeight();
        Objects.requireNonNull(шрифт);
        int низ = n - (int)Math.round(BubbleHud.подъём(игра, n2, 9));
        for (int i = строки.size() - 1; i >= 0; --i) {
            FormattedCharSequence строка = (FormattedCharSequence)строки.get(i);
            int ширина = шрифт.width(строка);
            int x = середина - ширина / 2;
            int n3 = строки.size() - 1 - i;
            Objects.requireNonNull(шрифт);
            int y = низ - n3 * (9 + 2);
            Objects.requireNonNull(шрифт);
            холст.fill(x - 3, y - 2, x + ширина + 3, y + 9, Integer.MIN_VALUE);
            холст.drawString(шрифт, строка, x, y, -1, true);
        }
    }

    private static double подъём(Minecraft игра, int высота, int строка) {
        int строкаДействия;
        int имя;
        double нужно = 0.0;
        int верх = высота - 62 - 2;
        int низПлашки = высота - 62 + строка;
        GuiTexts гуи = (GuiTexts)игра.gui;
        if (гуи.mcfriend$таймерИмени() > 0 && !гуи.mcfriend$предметИмени().isEmpty() && низПлашки > (имя = высота - 59 + (игра.gameMode != null && !игра.gameMode.canHurtPlayer() ? 14 : 0)) - 3 && верх < имя + строка + 2) {
            нужно = Math.max(нужно, (double)(низПлашки - (имя - 3)));
        }
        if (гуи.mcfriend$таймерСтроки() > 0 && (double)низПлашки - нужно > (double)((строкаДействия = высота - 68 - 4) - 4) && (double)верх - нужно < (double)(строкаДействия + строка + 2)) {
            нужно = низПлашки - (строкаДействия - 4);
        }
        long сейчас = Util.getMillis();
        double шаг = Math.min(1.0, (double)(сейчас - поднятаВ) / 1000.0);
        поднятаВ = сейчас;
        if (Math.abs(нужно - (поднята += (нужно - поднята) * (1.0 - Math.exp(-шаг / 0.08)))) < 0.3) {
            поднята = нужно;
        }
        return поднята;
    }

    private static Entity найти(Player игрок) {
        Entity лучший = null;
        double ближе = 576.0;
        for (Entity рядом : игрок.level().getEntities((Entity)игрок, игрок.getBoundingBox().inflate(24.0))) {
            double даль;
            Bubble облако;
            String текст;
            if (!(рядом instanceof Speaks)) continue;
            Speaks говорит = (Speaks)рядом;
            if (!(рядом instanceof LivingEntity) || (текст = (облако = говорит.bubble()).текст()) == null || текст.isEmpty() || где == Где.НАД_ГОЛОВОЙ && BubbleHud.смотрит(игрок, рядом) || !((даль = игрок.distanceToSqr(рядом)) < ближе)) continue;
            ближе = даль;
            лучший = рядом;
        }
        return лучший;
    }

    private static boolean смотрит(Player игрок, Entity кто) {
        Vec3 куда = игрок.getViewVector(1.0f).normalize();
        Vec3 туда = кто.getEyePosition().subtract(игрок.getEyePosition());
        double длина = туда.length();
        if (длина < 1.0E-4) {
            return true;
        }
        double косинус = куда.dot(туда.scale(1.0 / длина));
        double угол = Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, косинус))));
        if (угол > 40.0) {
            return false;
        }
        return игрок.hasLineOfSight(кто);
    }

    @Environment(value=EnvType.CLIENT)
    public static enum Где {
        НАД_ГОЛОВОЙ,
        НАД_ИНВЕНТАРЁМ,
        И_ТАМ_И_ТАМ;

    }
}

