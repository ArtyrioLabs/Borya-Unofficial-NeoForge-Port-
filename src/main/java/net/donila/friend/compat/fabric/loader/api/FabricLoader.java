package net.donila.friend.compat.fabric.loader.api;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;
import java.nio.file.Path;

public final class FabricLoader {
    private static final FabricLoader INSTANCE = new FabricLoader();
    private FabricLoader() {}
    public static FabricLoader getInstance() { return INSTANCE; }
    public Path getConfigDir() { return FMLPaths.CONFIGDIR.get(); }
    public Path getGameDir() { return FMLPaths.GAMEDIR.get(); }
    public boolean isDevelopmentEnvironment() { return false; }
    public boolean isModLoaded(String modid) { return ModList.get().isLoaded(modid); }

    public java.util.Optional<ModContainer> getModContainer(String modid) {
        return ModList.get().getModContainerById(modid).map(c -> new ModContainer(c.getModInfo().getVersion().toString()));
    }

    public static final class ModContainer {
        private final ModMetadata metadata;
        public ModContainer(String ver) { this.metadata = new ModMetadata(ver); }
        public ModMetadata getMetadata() { return metadata; }
    }

    public static final class ModMetadata {
        private final Version version;
        public ModMetadata(String ver) { this.version = new Version(ver); }
        public Version getVersion() { return version; }
    }

    public static final class Version {
        private final String friendly;
        public Version(String friendly) { this.friendly = friendly; }
        public String getFriendlyString() { return friendly; }
    }
}
