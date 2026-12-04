package net.donila.friend.compat.fabric.fabric.api.itemgroup.v1;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import java.util.*;

public final class ItemGroupEvents {
    @FunctionalInterface
    public interface ModifyEntries {
        void modifyEntries(FabricItemGroupEntries entries);
    }

    public static final class FabricItemGroupEntries {
        private final BuildCreativeModeTabContentsEvent event;
        public FabricItemGroupEntries(BuildCreativeModeTabContentsEvent event) { this.event = event; }
        public void accept(ItemLike item) { event.accept(item); }
        public void accept(ItemStack stack) { event.accept(stack); }
    }

    public static final class EventProxy {
        private final ResourceKey<CreativeModeTab> key;
        EventProxy(ResourceKey<CreativeModeTab> key) { this.key = key; }
        public void register(ModifyEntries listener) {
            LISTENERS.computeIfAbsent(key, k -> new ArrayList<>()).add(listener);
        }
    }

    private static final Map<ResourceKey<CreativeModeTab>, List<ModifyEntries>> LISTENERS = new HashMap<>();

    public static EventProxy modifyEntriesEvent(ResourceKey<CreativeModeTab> key) {
        return new EventProxy(key);
    }

    public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        List<ModifyEntries> list = LISTENERS.get(event.getTabKey());
        if (list != null) {
            FabricItemGroupEntries entries = new FabricItemGroupEntries(event);
            for (ModifyEntries m : list) m.modifyEntries(entries);
        }
    }
}
