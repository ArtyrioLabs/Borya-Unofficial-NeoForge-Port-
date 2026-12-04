/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper
 *  net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenEvents
 *  net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenKeyboardEvents
 *  net.donila.friend.compat.fabric.loader.api.FabricLoader
 *  net.minecraft.client.server.IntegratedServer
 *  net.minecraft.world.Difficulty
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.LevelSettings
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess
 *  com.mojang.blaze3d.platform.InputConstants.Type
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.world.level.levelgen.WorldOptions
 *  net.minecraft.world.level.levelgen.presets.WorldPresets
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.world.level.WorldDataConfiguration
 *  net.minecraft.world.level.levelgen.WorldDimensions
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.client;

import java.io.IOException;
import java.util.function.Function;
import net.donila.friend.McFriend;
import net.donila.friend.debug.Проверка;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenEvents;
import net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.donila.friend.compat.fabric.loader.api.FabricLoader;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.storage.LevelStorageSource;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldDimensions;
import net.minecraft.server.MinecraftServer;

@Environment(value=EnvType.CLIENT)
public final class ПроверкаКлиент {
    private static KeyMapping клавиша;
    private static int вошёлТиков;
    private static final int ДАТЬ_ПРОГРУЗИТЬСЯ = 40;
    private static boolean удалитьУход;
    private static int удалитьЧерез;

    private ПроверкаКлиент() {
    }

    public static void register() {
        if (!FabricLoader.getInstance().isDevelopmentEnvironment()) {
            return;
        }
        клавиша = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.check", InputConstants.Type.KEYSYM, 79, "category.mcfriend"));
        ClientTickEvents.END_CLIENT_TICK.register(ПроверкаКлиент::тик);
        ScreenEvents.AFTER_INIT.register((игра, экран, ширина, высота) -> {
            if (экран instanceof TitleScreen) {
                ScreenKeyboardEvents.afterKeyPress((Screen)экран).register((э, код, скан, моды) -> {
                    if (клавиша.matches(код, скан) && игра.screen == э) {
                        if (Screen.hasControlDown() && Screen.hasShiftDown()) {
                            ПроверкаКлиент.открытьУход(игра);
                        } else {
                            ПроверкаКлиент.открыть(игра);
                        }
                    }
                });
            }
        });
    }

    private static void тик(Minecraft игра) {
        IntegratedServer идёт = игра.getSingleplayerServer();
        if (идёт != null && Проверка.мусорный((MinecraftServer)идёт)) {
            удалитьУход = true;
        }
        if (удалитьУход && идёт == null && игра.screen instanceof TitleScreen && --удалитьЧерез <= 0) {
            удалитьЧерез = 20;
            boolean bl = удалитьУход = !ПроверкаКлиент.удалитьМирУхода(игра);
        }
        while (клавиша.consumeClick()) {
            if (игра.screen != null || игра.player == null) continue;
            ПроверкаКлиент.поставить(игра, Screen.hasShiftDown());
        }
        if (вошёлТиков >= 0 && игра.player != null && игра.screen == null && ++вошёлТиков >= 40) {
            вошёлТиков = -1;
            ПроверкаКлиент.поставить(игра, false);
        }
    }

    private static void поставить(Minecraft игра, boolean дальше) {
        IntegratedServer сервер = игра.getSingleplayerServer();
        if (сервер != null) {
            сервер.execute(() -> Проверка.клавиша((MinecraftServer)сервер, дальше));
        }
    }

    private static void открытьУход(Minecraft игра) {
        if (!ПроверкаКлиент.удалитьМирУхода(игра)) {
            return;
        }
        вошёлТиков = 0;
        LevelSettings настройки = new LevelSettings("Боря: проверка ухода", GameType.SURVIVAL, false, Difficulty.NORMAL, true, new GameRules(), WorldDataConfiguration.DEFAULT);
        Function<RegistryAccess, WorldDimensions> измерения = WorldPresets::createNormalWorldDimensions;
        игра.createWorldOpenFlows().createFreshLevel("borya-uhod-proverka", настройки, new WorldOptions(20261031L, true, false), измерения, (Screen)new TitleScreen());
    }

    private static boolean удалитьМирУхода(Minecraft игра) {
        if (!игра.getLevelSource().levelExists("borya-uhod-proverka")) {
            return true;
        }
        try (LevelStorageSource.LevelStorageAccess доступ = игра.getLevelSource().createAccess("borya-uhod-proverka")) {
            доступ.deleteLevel();
            McFriend.LOGGER.info("ПРОВЕРКА | мусорный мир «{}» удалён", (Object)"Боря: проверка ухода");
            return true;
        } catch (IOException | RuntimeException беда) {
            McFriend.LOGGER.warn("ПРОВЕРКА | мусорный мир «{}» не удалил: {}", (Object)"Боря: проверка ухода", (Object)беда.toString());
            return false;
        }
    }

    private static void открыть(Minecraft игра) {
        вошёлТиков = 0;
        if (игра.getLevelSource().levelExists("Проверка")) {
            игра.createWorldOpenFlows().openWorld("Проверка", () -> игра.setScreen((Screen)new TitleScreen()));
            return;
        }
        LevelSettings настройки = new LevelSettings("Проверка", GameType.SURVIVAL, false, Difficulty.NORMAL, true, new GameRules(), WorldDataConfiguration.DEFAULT);
        Function<RegistryAccess, WorldDimensions> измерения = WorldPresets::createNormalWorldDimensions;
        игра.createWorldOpenFlows().createFreshLevel("Проверка", настройки, new WorldOptions(20261031L, true, false), измерения, (Screen)new TitleScreen());
    }

    static {
        вошёлТиков = -1;
    }
}

