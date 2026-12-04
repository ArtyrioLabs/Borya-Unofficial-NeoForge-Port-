/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.Font.DisplayMode
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 */
package net.donila.friend.client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Sounds;
import net.donila.friend.talk.Speaks;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;

@Environment(value=EnvType.CLIENT)
public final class Bubbles {
    private static final float ВЫШЕ = 0.5f;
    private static final double ДАЛЕКО = 24.0;
    private static final double СЛЫШНО = 32.0;
    private static final int ШИРИНА = 140;
    private static final int СТРОК = 3;
    private static final int ФОН = Integer.MIN_VALUE;
    private static final int БЕЛЫЙ = -1;
    private static final int ПУСТО = 0;
    private static final int ЯРКО = 0xF000F0;
    private static final Map<Integer, Integer> СКАЗАННОЕ = new HashMap<Integer, Integer>();

    private Bubbles() {
    }

    public static void draw(Entity who, PoseStack pose, MultiBufferSource buffers, int light) {
        Speaks говорящий;
        block8: {
            block7: {
                if (!(who instanceof Speaks)) break block7;
                говорящий = (Speaks)who;
                if (!who.isInvisible()) break block8;
            }
            return;
        }
        Bubble облако = говорящий.bubble();
        String текст = облако.текст();
        if (текст == null || текст.isEmpty()) {
            return;
        }
        Minecraft игра = Minecraft.getInstance();
        EntityRenderDispatcher рисует = игра.getEntityRenderDispatcher();
        if (рисует.distanceToSqr(who) > 576.0) {
            return;
        }
        Font шрифт = игра.font;
        List строки = шрифт.split((FormattedText)Component.literal((String)текст), 140);
        if (строки.isEmpty()) {
            return;
        }
        int всего = Math.min(3, строки.size());
        pose.pushPose();
        pose.translate(0.0f, who.getBbHeight() + 0.5f, 0.0f);
        pose.mulPose(рисует.cameraOrientation());
        pose.scale(0.025f, -0.025f, 0.025f);
        Objects.requireNonNull(шрифт);
        int высота = всего * 9;
        for (int i = 0; i < всего; ++i) {
            FormattedCharSequence строка = (FormattedCharSequence)строки.get(i);
            float слева = (float)(-шрифт.width(строка)) / 2.0f;
            Objects.requireNonNull(шрифт);
            float сверху = i * 9 - высота;
            шрифт.drawInBatch(строка, слева, сверху, 0, false, pose.last().pose(), buffers, Font.DisplayMode.NORMAL, Integer.MIN_VALUE, 0xF000F0);
            шрифт.drawInBatch(строка, слева, сверху, -1, true, pose.last().pose(), buffers, Font.DisplayMode.NORMAL, 0, 0xF000F0);
        }
        pose.popPose();
    }

    public static void слушать(Minecraft игра) {
        if (игра.player == null || игра.level == null) {
            return;
        }
        for (Entity рядом : игра.level.entitiesForRendering()) {
            if (!(рядом instanceof Speaks)) continue;
            Speaks говорит = (Speaks)рядом;
            if (рядом.distanceToSqr((Entity)игра.player) > 1024.0) continue;
            Bubble облако = говорит.bubble();
            int номер = облако.номер();
            Integer было = СКАЗАННОЕ.put(рядом.getId(), номер);
            if (было == null || было == номер || облако.текст().isEmpty() && !"мурчит".equals(облако.настроение())) continue;
            Sounds.мяу(рядом, облако.настроение());
        }
    }
}

