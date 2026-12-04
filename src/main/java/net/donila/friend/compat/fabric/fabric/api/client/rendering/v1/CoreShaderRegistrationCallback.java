package net.donila.friend.compat.fabric.fabric.api.client.rendering.v1;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;

import java.io.IOException;
import java.util.function.Consumer;

public interface CoreShaderRegistrationCallback {
    interface RegistrationContext {
        void register(ResourceLocation id, VertexFormat vertexFormat, Consumer<ShaderInstance> loadCallback) throws IOException;
    }

    Event<CoreShaderRegistrationCallback> EVENT = new Event<>(l -> ctx -> {
        for (var x : l) x.registerShaders(ctx);
    });

    void registerShaders(RegistrationContext context) throws IOException;
}
