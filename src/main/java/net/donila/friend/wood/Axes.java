/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TieredItem
 *  net.minecraft.world.item.Tiers
 *  net.minecraft.world.level.block.Blocks
 */
package net.donila.friend.wood;

import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.item.Чары;
import net.donila.friend.skills.OpenSkills;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.Blocks;

public final class Axes {
    private Axes() {
    }

    public static int ступень(ItemStack чем) {
        Item class_17922;
        if (чем.isEmpty() || !(чем.getItem() instanceof AxeItem) || !((class_17922 = чем.getItem()) instanceof TieredItem)) {
            return 0;
        }
        TieredItem t = (TieredItem)class_17922;
        if (t.getTier() == Tiers.WOOD) {
            return 1;
        }
        if (t.getTier() == Tiers.STONE || t.getTier() == Tiers.GOLD) {
            return 2;
        }
        if (t.getTier() == Tiers.IRON) {
            return 3;
        }
        if (t.getTier() == Tiers.DIAMOND) {
            return 4;
        }
        return 5;
    }

    public static int умеет() {
        return OpenSkills.инструменты();
    }

    public static boolean годится(ItemStack чем) {
        int с = Axes.ступень(чем);
        return с > 0 && с <= Axes.умеет();
    }

    public static double скорость(ItemStack топор) {
        double с = топор.getDestroySpeed(Blocks.OAK_LOG.defaultBlockState());
        return с > 1.0 ? с + Чары.эффективность(топор) : с;
    }

    public static int ранг(ItemStack топор) {
        if (Axes.ступень(топор) == 0) {
            return 0;
        }
        int быстрота = (int)Math.min(499L, Math.round(Axes.скорость(топор) * 10.0));
        return (Axes.золотой(топор) ? 1 : 500) + быстрота;
    }

    private static boolean золотой(ItemStack топор) {
        TieredItem t;
        Item class_17922 = топор.getItem();
        return class_17922 instanceof TieredItem && (t = (TieredItem)class_17922).getTier() == Tiers.GOLD;
    }

    public static ItemStack лучший(WalkerEntity who) {
        ItemStack лучший = Axes.годится(who.getMainHandItem()) ? who.getMainHandItem() : ItemStack.EMPTY;
        for (int i = 0; i < who.bag().getContainerSize(); ++i) {
            ItemStack s = who.bag().getItem(i);
            if (!Axes.годится(s) || Axes.ранг(s) <= Axes.ранг(лучший)) continue;
            лучший = s;
        }
        return лучший;
    }

    public static int ступеньУ(WalkerEntity who) {
        int с = Axes.годится(who.getMainHandItem()) ? Axes.ступень(who.getMainHandItem()) : 0;
        for (int i = 0; i < who.bag().getContainerSize(); ++i) {
            ItemStack s = who.bag().getItem(i);
            if (!Axes.годится(s)) continue;
            с = Math.max(с, Axes.ступень(s));
        }
        return с;
    }

    public static int сколько(int ступень, int выбрано) {
        if (ступень >= 4) {
            boolean можно = выбрано == 16 || выбрано == 32 || выбрано == 64 || ступень >= 5 && выбрано == 128;
            return можно ? выбрано : 32;
        }
        return ступень >= 2 ? 32 : 16;
    }
}

