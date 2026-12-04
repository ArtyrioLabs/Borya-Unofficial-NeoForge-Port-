package net.donila.friend.compat.fabric.fabric.api.networking.v1;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.HashMap;
import java.util.Map;

public final class ServerPlayNetworking {
    public interface Context {
        ServerPlayer player();
        MinecraftServer server();
    }

    @FunctionalInterface
    public interface PlayPayloadHandler<T extends CustomPacketPayload> {
        void receive(T payload, Context context);
    }

    private static final Map<CustomPacketPayload.Type<?>, PlayPayloadHandler<?>> HANDLERS = new HashMap<>();

    public static <T extends CustomPacketPayload> void registerGlobalReceiver(
            CustomPacketPayload.Type<T> type, PlayPayloadHandler<T> handler) {
        HANDLERS.put(type, handler);
    }

    public static void send(ServerPlayer player, CustomPacketPayload payload) {
        if (player != null) {
            PacketDistributor.sendToPlayer(player, payload);
        }
    }

    public static boolean canSend(ServerPlayer player, CustomPacketPayload.Type<?> type) {
        return player != null && player.connection != null;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static void dispatch(CustomPacketPayload payload, IPayloadContext ctx) {
        PlayPayloadHandler handler = HANDLERS.get(payload.type());
        if (handler == null) return;
        if (ctx.player() instanceof ServerPlayer sp) {
            Context c = new Context() {
                @Override public ServerPlayer player() { return sp; }
                @Override public MinecraftServer server() { return sp.getServer(); }
            };
            handler.receive(payload, c);
        }
    }
}
