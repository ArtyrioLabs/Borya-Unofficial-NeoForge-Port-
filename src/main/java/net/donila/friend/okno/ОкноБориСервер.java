/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerTickEvents
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.PayloadTypeRegistry
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking
 *  net.minecraft.world.Container
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.Level
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.SimpleMenuProvider
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.okno;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.okno.МирВокругБори;
import net.donila.friend.okno.ОкноБори;
import net.donila.friend.okno.ОкноБориМир;
import net.donila.friend.okno.ОкноБориОткрыть;
import net.donila.friend.okno.ОкноБориСостояние;
import net.donila.friend.okno.ОкноБориСущества;
import net.donila.friend.okno.ОкноБориФигура;
import net.donila.friend.task.Task;
import net.donila.friend.task.Вернуть;
import net.donila.friend.task.ДругойМир;
import net.donila.friend.task.Получил;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.PayloadTypeRegistry;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.MinecraftServer;

public final class ОкноБориСервер {
    static final int ЧАСТО = 10;
    static final int МИР = 5;

    private ОкноБориСервер() {
    }

    public static void register() {
        ОкноБори.ТИП.getClass();
        PayloadTypeRegistry.playC2S().register(ОкноБориОткрыть.TYPE, ОкноБориОткрыть.CODEC);
        PayloadTypeRegistry.playS2C().register(ОкноБориСостояние.TYPE, ОкноБориСостояние.CODEC);
        PayloadTypeRegistry.playS2C().register(ОкноБориФигура.TYPE, ОкноБориФигура.CODEC);
        PayloadTypeRegistry.playS2C().register(ОкноБориМир.TYPE, ОкноБориМир.CODEC);
        PayloadTypeRegistry.playS2C().register(ОкноБориСущества.TYPE, ОкноБориСущества.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ОкноБориОткрыть.TYPE, (просьба, context) -> context.server().execute(() -> ОкноБориСервер.открыть(context.player())));
        ServerTickEvents.END_SERVER_TICK.register(ОкноБориСервер::тик);
    }

    public static BoryaEntity чей(ServerPlayer игрок) {
        BoryaEntity тут = игрок.serverLevel().getEntities(ModEntities.BORYA, б -> б.isAlive()).stream().min(Comparator.comparingDouble(arg_0 -> ((ServerPlayer)игрок).distanceToSqr(arg_0))).orElse(null);
        if (тут == null && !ДругойМир.верхний((Level)игрок.serverLevel())) {
            for (ServerLevel мир : игрок.server.getAllLevels()) {
                if (тут != null || !ДругойМир.верхний((Level)мир)) continue;
                тут = мир.getEntities(ModEntities.BORYA, б -> б.isAlive()).stream().findFirst().orElse(null);
            }
        }
        return тут;
    }

    static void открыть(ServerPlayer игрок) {
        BoryaEntity боря = ОкноБориСервер.чей(игрок);
        if (боря == null) {
            игрок.displayClientMessage((Component)Component.literal((String)"Бори в этом мире нет"), true);
            return;
        }
        игрок.openMenu((MenuProvider)new SimpleMenuProvider((id, твой, кто) -> new ОкноБори(id, твой, боря), (Component)Component.literal((String)"Боря")));
        ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориСостояние.из(боря));
        ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориФигура.из(боря));
        ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориСущества.из(боря));
        AbstractContainerMenu class_17032 = игрок.containerMenu;
        if (class_17032 instanceof ОкноБори) {
            ОкноБори окно = (ОкноБори)class_17032;
            ОкноБориСервер.послатьМир(игрок, окно);
        }
    }

    static void послатьМир(ServerPlayer игрок, ОкноБори окно) {
        ОкноБориМир мир;
        ОкноБориМир окноБориМир = мир = окно.чей() == null ? null : МирВокругБори.что(окно.мир, окно.чей());
        if (мир != null) {
            ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)мир);
        }
    }

    static Set<Integer> вРуках(BoryaEntity боря) {
        HashSet<Integer> заняты = new HashSet<Integer>();
        int правая = МешокБори.своя(боря.getMainHandItem());
        if (правая >= 0 && правая != 35) {
            заняты.add(правая);
        }
        Task дело = боря.tasks().current();
        if (боря.getOffhandItem().is(Items.SHIELD) && !(дело instanceof Получил) && !(дело instanceof Вернуть)) {
            заняты.add(34);
        }
        return заняты;
    }

    static void тик(MinecraftServer сервер) {
        Object окно;
        AbstractContainerMenu class_17032;
        for (ServerPlayer игрок : сервер.getPlayerList().getPlayers()) {
            class_17032 = игрок.containerMenu;
            if (!(class_17032 instanceof ОкноБори) || ((ОкноБори)((Object)(окно = (ОкноБори)class_17032))).чей() == null) continue;
            ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориФигура.из(((ОкноБори)((Object)окно)).чей()));
            ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориСущества.из(((ОкноБори)((Object)окно)).чей()));
        }
        if (сервер.getTickCount() % 5 == 0) {
            for (ServerPlayer игрок : сервер.getPlayerList().getPlayers()) {
                class_17032 = игрок.containerMenu;
                if (!(class_17032 instanceof ОкноБори)) continue;
                окно = (ОкноБори)class_17032;
                ОкноБориСервер.послатьМир(игрок, (ОкноБори)((Object)окно));
            }
        }
        if (сервер.getTickCount() % 10 != 0) {
            return;
        }
        for (ServerLevel мир : сервер.getAllLevels()) {
            for (BoryaEntity боря : мир.getEntities(ModEntities.BORYA, б -> б.isAlive())) {
                Container class_12632 = боря.bag();
                if (!(class_12632 instanceof МешокБори)) continue;
                МешокБори мешок = (МешокБори)class_12632;
                мешок.прибрать(ОкноБориСервер.вРуках(боря));
            }
        }
        for (ServerPlayer игрок : сервер.getPlayerList().getPlayers()) {
            class_17032 = игрок.containerMenu;
            if (!(class_17032 instanceof ОкноБори) || ((ОкноБори)((Object)(окно = (ОкноБори)class_17032))).чей() == null) continue;
            ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)ОкноБориСостояние.из(((ОкноБори)((Object)окно)).чей()));
        }
    }
}

