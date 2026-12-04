/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ClickType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.core.NonNullList
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.item.Equipable
 *  net.minecraft.world.flag.FeatureFlags
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.okno;

import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.okno.МирВокругБори;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.core.registries.BuiltInRegistries;

public final class ОкноБори
extends AbstractContainerMenu {
    public static final MenuType<ОкноБори> ТИП = new MenuType<>(ОкноБори::new, FeatureFlags.VANILLA_SET);
    public static void registerMenu(net.neoforged.neoforge.registries.RegisterEvent.RegisterHelper<MenuType<?>> helper) {
        helper.register(McFriend.id("borya_window"), ТИП);
    }
    public static final int БОРИНЫХ = 12;
    public static final int ПЕРВАЯ_БРОНЯ = 8;
    public static final EquipmentSlot[] БРОНЯ = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private final BoryaEntity чей;
    public final МирВокругБори.Послано мир = new МирВокругБори.Послано();

    public ОкноБори(int id, Inventory твой) {
        this(id, (Container)new МешокБори(), new Броня(null), null);
    }

    public ОкноБори(int id, Inventory твой, BoryaEntity боря) {
        this(id, боря.bag(), new Броня(боря), боря);
    }

    private ОкноБори(int id, Container мешок, Container броня, BoryaEntity боря) {
        super(ТИП, id);
        int i;
        this.чей = боря;
        for (i = 0; i < МешокБори.В_ОКНЕ.length; ++i) {
            this.addSlot(new Смотреть(мешок, МешокБори.В_ОКНЕ[i]));
        }
        for (i = 0; i < БРОНЯ.length; ++i) {
            this.addSlot(new Смотреть(броня, i));
        }
    }

    public BoryaEntity чей() {
        return this.чей;
    }

    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    public void clicked(int slot, int button, ClickType type, Player player) {
    }

    public boolean stillValid(Player player) {
        return this.чей == null || this.чей.isAlive() && !this.чей.isRemoved();
    }

    public static final class Броня
    implements Container {
        private final BoryaEntity боря;
        private final NonNullList<ItemStack> у_клиента = NonNullList.withSize(4, ItemStack.EMPTY);

        public Броня(BoryaEntity боря) {
            this.боря = боря;
        }

        public int getContainerSize() {
            return 4;
        }

        public boolean isEmpty() {
            for (int i = 0; i < 4; ++i) {
                if (this.getItem(i).isEmpty()) continue;
                return false;
            }
            return true;
        }

        public ItemStack getItem(int i) {
            return this.боря == null ? (ItemStack)this.у_клиента.get(i) : this.боря.getItemBySlot(БРОНЯ[i]);
        }

        public ItemStack removeItem(int i, int сколько) {
            ItemStack там = this.getItem(i);
            if (там.isEmpty() || сколько <= 0) {
                return ItemStack.EMPTY;
            }
            ItemStack взял = там.split(сколько);
            if (там.isEmpty()) {
                this.setItem(i, ItemStack.EMPTY);
            }
            return взял;
        }

        public ItemStack removeItemNoUpdate(int i) {
            ItemStack там = this.getItem(i);
            this.setItem(i, ItemStack.EMPTY);
            return там;
        }

        public void setItem(int i, ItemStack s) {
            if (this.боря == null) {
                this.у_клиента.set(i, s);
            } else {
                this.боря.setItemSlot(БРОНЯ[i], s);
            }
        }

        public boolean canPlaceItem(int i, ItemStack s) {
            Equipable в = Equipable.get((ItemStack)s);
            return в != null && в.getEquipmentSlot() == БРОНЯ[i];
        }

        public int getMaxStackSize() {
            return 1;
        }

        public void setChanged() {
        }

        public boolean stillValid(Player player) {
            return true;
        }

        public void clearContent() {
            for (int i = 0; i < 4; ++i) {
                this.setItem(i, ItemStack.EMPTY);
            }
        }
    }

    private static final class Смотреть
    extends Slot {
        Смотреть(Container ящик, int место) {
            super(ящик, место, 0, 0);
        }

        public boolean mayPlace(ItemStack s) {
            return false;
        }

        public boolean mayPickup(Player player) {
            return false;
        }
    }
}

