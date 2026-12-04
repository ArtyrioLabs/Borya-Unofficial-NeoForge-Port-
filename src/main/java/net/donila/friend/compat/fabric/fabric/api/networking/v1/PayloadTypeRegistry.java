package net.donila.friend.compat.fabric.fabric.api.networking.v1;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.*;

public final class PayloadTypeRegistry {
    public record Entry<T extends CustomPacketPayload>(
            CustomPacketPayload.Type<T> type,
            StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {}

    private static final List<Entry<?>> S2C = new ArrayList<>();
    private static final List<Entry<?>> C2S = new ArrayList<>();

    private static final Registrar S2C_REG = new Registrar(S2C);
    private static final Registrar C2S_REG = new Registrar(C2S);

    public static final class Registrar {
        private final List<Entry<?>> list;
        Registrar(List<Entry<?>> list) { this.list = list; }
        public <T extends CustomPacketPayload> void register(
                CustomPacketPayload.Type<T> type,
                StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {
            list.add(new Entry<>(type, codec));
        }
    }

    public static Registrar playS2C() { return S2C_REG; }
    public static Registrar playC2S() { return C2S_REG; }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar reg = event.registrar("1");
        for (Entry e : C2S) {
            reg.playToServer(e.type(), e.codec(), (payload, ctx) -> ServerPlayNetworking.dispatch(payload, ctx));
        }
        for (Entry e : S2C) {
            reg.playToClient(e.type(), e.codec(), (payload, ctx) -> net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking.dispatch(payload, ctx));
        }
    }
}
