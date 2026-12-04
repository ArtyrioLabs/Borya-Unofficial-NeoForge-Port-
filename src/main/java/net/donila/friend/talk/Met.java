/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 */
package net.donila.friend.talk;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

public final class Met {
    private final Map<ResourceLocation, Integer> сколько = new LinkedHashMap<ResourceLocation, Integer>();
    private final Set<String> сказаноРаз = new HashSet<String>();
    private final Map<ResourceLocation, Set<String>> колода = new LinkedHashMap<ResourceLocation, Set<String>>();
    private final Map<ResourceLocation, String> прошлая = new LinkedHashMap<ResourceLocation, String>();
    private boolean молчит;

    public Set<String> колода(ResourceLocation вид) {
        return this.колода.computeIfAbsent(вид, любой -> new HashSet());
    }

    public String прошлая(ResourceLocation вид) {
        return this.прошлая.get(вид);
    }

    public void молчит(boolean да) {
        this.молчит = да;
    }

    public void прошлая(ResourceLocation вид, String текст) {
        if (this.молчит) {
            return;
        }
        this.прошлая.put(вид, текст);
    }

    public int встреч(ResourceLocation вид) {
        return this.сколько.getOrDefault(вид, 0);
    }

    public void встретил(ResourceLocation вид) {
        if (this.молчит) {
            return;
        }
        this.сколько.merge(вид, 1, Integer::sum);
    }

    public boolean сказанаРаз(ResourceLocation вид, String текст) {
        return this.сказаноРаз.contains(Met.ключ(вид, текст));
    }

    public void сказалРаз(ResourceLocation вид, String текст) {
        if (this.молчит) {
            return;
        }
        this.сказаноРаз.add(Met.ключ(вид, текст));
    }

    public void забыть(ResourceLocation вид) {
        this.сколько.remove(вид);
        this.сказаноРаз.removeIf(к -> к.startsWith(String.valueOf(вид) + "|"));
        this.колода.remove(вид);
        this.прошлая.remove(вид);
    }

    public Map<ResourceLocation, Integer> снимок() {
        return new LinkedHashMap<ResourceLocation, Integer>(this.сколько);
    }

    private static String ключ(ResourceLocation вид, String текст) {
        return String.valueOf(вид) + "|" + текст;
    }

    public void save(CompoundTag tag) {
        CompoundTag встречи = new CompoundTag();
        for (Map.Entry<ResourceLocation, Integer> entry : this.сколько.entrySet()) {
            встречи.putInt(entry.getKey().toString(), entry.getValue().intValue());
        }
        ListTag раз = new ListTag();
        for (String string : this.сказаноРаз) {
            раз.add(StringTag.valueOf((String)string));
        }
        CompoundTag class_24872 = new CompoundTag();
        for (Map.Entry<ResourceLocation, Set<String>> entry : this.колода.entrySet()) {
            ListTag class_24992 = new ListTag();
            for (String текст : entry.getValue()) {
                class_24992.add(StringTag.valueOf((String)текст));
            }
            class_24872.put(entry.getKey().toString(), (Tag)class_24992);
        }
        CompoundTag class_24873 = new CompoundTag();
        for (Map.Entry<ResourceLocation, String> entry : this.прошлая.entrySet()) {
            class_24873.putString(entry.getKey().toString(), entry.getValue());
        }
        CompoundTag class_24874 = new CompoundTag();
        class_24874.put("сколько", (Tag)встречи);
        class_24874.put("один раз", (Tag)раз);
        class_24874.put("колода", (Tag)class_24872);
        class_24874.put("прошлая", (Tag)class_24873);
        tag.put("Встречи", (Tag)class_24874);
    }

    public void load(CompoundTag tag) {
        this.сколько.clear();
        this.сказаноРаз.clear();
        this.колода.clear();
        this.прошлая.clear();
        if (!tag.contains("Встречи")) {
            return;
        }
        CompoundTag всё = tag.getCompound("Встречи");
        CompoundTag встречи = всё.getCompound("сколько");
        for (String вид : встречи.getAllKeys()) {
            ResourceLocation кто = ResourceLocation.tryParse((String)вид);
            if (кто == null) continue;
            this.сколько.put(кто, встречи.getInt(вид));
        }
        ListTag раз = всё.getList("один раз", 8);
        for (int i = 0; i < раз.size(); ++i) {
            this.сказаноРаз.add(раз.getString(i));
        }
        CompoundTag колоды = всё.getCompound("колода");
        for (String вид : колоды.getAllKeys()) {
            ResourceLocation кто = ResourceLocation.tryParse((String)вид);
            if (кто == null) continue;
            ListTag сказано = колоды.getList(вид, 8);
            for (int i = 0; i < сказано.size(); ++i) {
                this.колода(кто).add(сказано.getString(i));
            }
        }
        CompoundTag последние = всё.getCompound("прошлая");
        for (String вид : последние.getAllKeys()) {
            ResourceLocation кто = ResourceLocation.tryParse((String)вид);
            if (кто == null) continue;
            this.прошлая.put(кто, последние.getString(вид));
        }
    }
}

