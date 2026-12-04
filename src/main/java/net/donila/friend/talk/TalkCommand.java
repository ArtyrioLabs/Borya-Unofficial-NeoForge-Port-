/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.LongArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  net.donila.friend.compat.fabric.fabric.api.command.v2.CommandRegistrationCallback
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 */
package net.donila.friend.talk;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.talk.Talk;
import net.donila.friend.compat.fabric.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class TalkCommand {
    private static final double NEAR = 32.0;

    private TalkCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal((String)"mcfriend").then(Commands.literal((String)"answer").then(Commands.argument((String)"line", (ArgumentType)LongArgumentType.longArg((long)1L)).then(Commands.argument((String)"index", (ArgumentType)IntegerArgumentType.integer((int)-1)).executes(TalkCommand::answer))))).then(Commands.literal((String)"talk").executes(TalkCommand::test))));
    }

    private static int answer(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = ((CommandSourceStack)context.getSource()).getPlayerOrException();
        Talk.Reply reply = Talk.answer(LongArgumentType.getLong(context, (String)"line"), IntegerArgumentType.getInteger(context, (String)"index"), player);
        player.sendSystemMessage((Component)Component.literal((String)(reply.taken() ? "→ " + reply.text() : "(" + reply.text() + ")")).withStyle(ChatFormatting.GRAY));
        return reply.taken() ? 1 : 0;
    }

    private static int test(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = ((CommandSourceStack)context.getSource()).getPlayerOrException();
        BoryaEntity who = null;
        double best = 1024.0;
        for (BoryaEntity one : player.serverLevel().getEntitiesOfClass(BoryaEntity.class, player.getBoundingBox().inflate(32.0))) {
            double distance = one.distanceToSqr((Entity)player);
            if (!(distance < best)) continue;
            best = distance;
            who = one;
        }
        if (who == null) {
            player.sendSystemMessage((Component)Component.literal((String)"(Бори рядом нет)").withStyle(ChatFormatting.GRAY));
            return 0;
        }
        BoryaEntity speaker = who;
        Talk.Line line = Talk.begin(speaker, player, "проверка", "Проверка разговора. Выбери ответ или промолчи.", List.of("да", "нет", "не знаю"), true, 20, speaker.switched("говорить через ЛЛМ"), null);
        line.then = answer -> player.sendSystemMessage((Component)Component.literal((String)("<" + speaker.getName().getString() + "> понял: «" + answer + "»")));
        return 1;
    }
}

