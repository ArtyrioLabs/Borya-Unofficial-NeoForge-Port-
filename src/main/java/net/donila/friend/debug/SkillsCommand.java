/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.donila.friend.compat.fabric.fabric.api.command.v2.CommandRegistrationCallback
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.network.chat.Component
 */
package net.donila.friend.debug;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.donila.friend.skills.FightProgress;
import net.donila.friend.skills.MineProgress;
import net.donila.friend.compat.fabric.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class SkillsCommand {
    private SkillsCommand() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal((String)"навыки").requires(кто -> кто.hasPermission(2))).then(((LiteralArgumentBuilder)Commands.literal((String)"уровень").executes(c -> SkillsCommand.уровни((CommandSourceStack)c.getSource(), 1))).then(Commands.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровни((CommandSourceStack)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(Commands.literal((String)"сброс").executes(c -> {
            FightProgress.сброс();
            return SkillsCommand.сказать((CommandSourceStack)c.getSource());
        }))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal((String)"шахта").then(((LiteralArgumentBuilder)Commands.literal((String)"уровень").executes(c -> SkillsCommand.уровниШахты((CommandSourceStack)c.getSource(), 1))).then(Commands.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100)).executes(c -> SkillsCommand.уровниШахты((CommandSourceStack)c.getSource(), IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько")))))).then(Commands.literal((String)"опыт").then(Commands.argument((String)"сколько", (ArgumentType)IntegerArgumentType.integer((int)1, (int)100000)).executes(c -> {
            MineProgress.добавитьОпыт(IntegerArgumentType.getInteger((CommandContext)c, (String)"сколько"));
            return SkillsCommand.сказатьШахта((CommandSourceStack)c.getSource());
        })))).then(Commands.literal((String)"сброс").executes(c -> {
            MineProgress.сброс();
            return SkillsCommand.сказатьШахта((CommandSourceStack)c.getSource());
        })))));
    }

    private static int уровни(CommandSourceStack откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            FightProgress.плюсУровень();
        }
        return SkillsCommand.сказать(откуда);
    }

    private static int сказать(CommandSourceStack откуда) {
        откуда.sendSuccess(() -> Component.literal((String)("Бой: уровень " + FightProgress.уровень() + ", очков " + FightProgress.очки())), false);
        return 1;
    }

    private static int уровниШахты(CommandSourceStack откуда, int сколько) {
        for (int i = 0; i < сколько; ++i) {
            MineProgress.плюсУровень();
        }
        return SkillsCommand.сказатьШахта(откуда);
    }

    private static int сказатьШахта(CommandSourceStack откуда) {
        откуда.sendSuccess(() -> Component.literal((String)("Шахта: уровень " + MineProgress.уровень() + ", очков " + MineProgress.очки() + ", опыт " + MineProgress.опыт() + " из " + MineProgress.нужноОпыта())), false);
        return 1;
    }
}

