/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.loader.api.FabricLoader
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.NbtIo
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.level.chunk.storage.ChunkSerializer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.storage.LevelResource
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.debug;

import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.compat.fabric.loader.api.FabricLoader;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.server.MinecraftServer;

public final class ОтметкаМир {
    static final int КУСКОВ = 2;
    private static final DateTimeFormatter КОГДА = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private ОтметкаМир() {
    }

    public static Path папка() {
        return FabricLoader.getInstance().getGameDir().resolve("mcfriend").resolve("отметки");
    }

    public static void сохранить(MinecraftServer сервер, int номер) {
        long начал = System.nanoTime();
        try {
            long байт;
            Path куда = ОтметкаМир.папка().resolve(LocalDateTime.now().format(КОГДА) + "_" + номер);
            Files.createDirectories(куда, new FileAttribute[0]);
            LinkedHashMap<ServerLevel, Set<ChunkPos>> куски = new LinkedHashMap<ServerLevel, Set<ChunkPos>>();
            StringBuilder что = new StringBuilder();
            ServerLevel верх = сервер.overworld();
            что.append(String.format(Locale.ROOT, "отметка %d; мир «%s», зерно %d; игровое время %d, день %d, время дня %d, %s%n", номер, сервер.getWorldData().getLevelName(), верх.getSeed(), верх.getGameTime(), верх.getDayTime() / 24000L, верх.getDayTime() % 24000L, верх.isThundering() ? "гроза" : (верх.isRaining() ? "дождь" : "ясно")));
            for (ServerPlayer игрок : сервер.getPlayerList().getPlayers()) {
                ОтметкаМир.вокруг(куски, игрок.serverLevel(), игрок.chunkPosition());
                NbtIo.writeCompressed((CompoundTag)игрок.saveWithoutId(new CompoundTag()), (Path)куда.resolve("ты.nbt"));
                что.append(String.format(Locale.ROOT, "ты: %.2f %.2f %.2f, %s%n", игрок.getX(), игрок.getY(), игрок.getZ(), игрок.serverLevel().dimension().location()));
            }
            int борь = 0;
            for (ServerLevel мир : сервер.getAllLevels()) {
                for (BoryaEntity боря : мир.getEntities(ModEntities.BORYA, кто -> true)) {
                    ОтметкаМир.вокруг(куски, мир, боря.chunkPosition());
                    CompoundTag весь = боря.saveWithoutId(new CompoundTag());
                    весь.putString("id", EntityType.getKey((EntityType)боря.getType()).toString());
                    NbtIo.writeCompressed((CompoundTag)весь, (Path)куда.resolve("боря-" + ++борь + ".nbt"));
                    что.append(String.format(Locale.ROOT, "Боря %d: %.2f %.2f %.2f, %s, дело «%s»%n", борь, боря.getX(), боря.getY(), боря.getZ(), мир.dimension().location(), боря.tasks().now()));
                }
            }
            int всего = 0;
            for (Map.Entry<ServerLevel, Set<ChunkPos>> entry : куски.entrySet()) {
                ServerLevel мир = entry.getKey();
                ListTag список = new ListTag();
                for (ChunkPos p : entry.getValue()) {
                    LevelChunk кусок = мир.getChunkSource().getChunkNow(p.x, p.z);
                    if (кусок == null) continue;
                    список.add(ChunkSerializer.write((ServerLevel)мир, (ChunkAccess)кусок));
                }
                CompoundTag всё = new CompoundTag();
                всё.putString("мир", мир.dimension().location().toString());
                всё.put("куски", (Tag)список);
                NbtIo.writeCompressed((CompoundTag)всё, (Path)куда.resolve("куски-" + ОтметкаМир.имяФайла(мир) + ".nbt"));
                всего += список.size();
                что.append(String.format(Locale.ROOT, "куски %s: %d из %d%n", мир.dimension().location(), список.size(), ((Set)entry.getValue()).size()));
            }
            верх.getDataStorage().save();
            Path данные = сервер.getWorldPath(LevelResource.ROOT).resolve("data");
            Path path = куда.resolve("данные");
            Files.createDirectories(path, new FileAttribute[0]);
            if (Files.isDirectory(данные, new LinkOption[0])) {
                try (Stream<Path> файлы = Files.list(данные);){
                    for (Path ф2 : (Iterable<Path>) файлы::iterator) {
                        if (!ф2.getFileName().toString().startsWith("mcfriend_")) continue;
                        Files.copy(ф2, path.resolve(ф2.getFileName()), new CopyOption[0]);
                    }
                }
            }
            Files.writeString(куда.resolve("что.txt"), (CharSequence)что.toString(), new OpenOption[0]);
            try (Stream<Path> все = Files.walk(куда, new FileVisitOption[0]);){
                байт = все.filter(x$0 -> Files.isRegularFile(x$0, new LinkOption[0])).mapToLong(ф -> ф.toFile().length()).sum();
            }
            McFriend.LOGGER.info("ОТМЕТКА {} | снимок мира: {} — кусков {}, Борь {}, {} КБ, {} мс", номер, куда.getFileName(), всего, борь, байт / 1024L, (System.nanoTime() - начал) / 1000000L);
        }
        catch (Exception беда) {
            McFriend.LOGGER.warn("ОТМЕТКА {} | снимок мира не сохранился: {}", (Object)номер, (Object)беда.toString());
        }
    }

    private static void вокруг(Map<ServerLevel, Set<ChunkPos>> куски, ServerLevel мир, ChunkPos середина) {
        Set свои = куски.computeIfAbsent(мир, м -> new LinkedHashSet());
        for (int dx = -2; dx <= 2; ++dx) {
            for (int dz = -2; dz <= 2; ++dz) {
                свои.add(new ChunkPos(середина.x + dx, середина.z + dz));
            }
        }
    }

    private static String имяФайла(ServerLevel мир) {
        return мир.dimension().location().toString().replace(':', '_').replace('/', '_');
    }
}

