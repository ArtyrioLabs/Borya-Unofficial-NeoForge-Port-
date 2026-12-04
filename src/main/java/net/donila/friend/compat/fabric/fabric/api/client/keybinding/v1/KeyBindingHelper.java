package net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1;

import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import java.util.ArrayList;
import java.util.List;

public final class KeyBindingHelper {
    private static final List<KeyMapping> KEYS = new ArrayList<>();
    private KeyBindingHelper() {}

    public static KeyMapping registerKeyBinding(KeyMapping keyMapping) {
        KEYS.add(keyMapping);
        return keyMapping;
    }

    public static com.mojang.blaze3d.platform.InputConstants.Key getBoundKeyOf(KeyMapping keyMapping) {
        return keyMapping.getKey();
    }

    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        for (KeyMapping k : KEYS) event.register(k);
    }
}
