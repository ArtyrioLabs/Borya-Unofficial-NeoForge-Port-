/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.donila.friend.compat.fabric.fabric.api.event.player.AttackEntityCallback
 *  net.minecraft.world.Container
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.core.Registry
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.SimpleMenuProvider
 *  net.minecraft.world.flag.FeatureFlags
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.entity;

import com.mojang.datafixers.util.Pair;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.okno.ОкноБори;
import net.donila.friend.compat.fabric.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.core.registries.BuiltInRegistries;

public final class BoryaBag
extends AbstractContainerMenu {
    public static final MenuType<BoryaBag> ТИП = new MenuType<>(BoryaBag::new, FeatureFlags.VANILLA_SET);

    public static void registerMenuNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(net.minecraft.core.registries.Registries.MENU, helper -> helper.register(McFriend.id("borya_bag"), ТИП));
    }
    static final int МЕШОК = 27;
    public static final int РУКА = 27;
    public static final int БРОНЯ = 28;
    public static final int ЯЧЕЙКИ = 32;
    public static final int БОРИНЫХ = 42 + МешокБори.ЗАПАСНЫЕ.length;
    public static final int РУКА_X = -30;
    public static final int РУКА_Y = 18;
    public static final int БРОНЯ_Y = 48;
    public static final int РЯДОВ = 5;
    private final Container мешок;
    private final BoryaEntity чей;
    private static final ResourceLocation[] СИЛУЭТ_БРОНИ = new ResourceLocation[]{InventoryMenu.EMPTY_ARMOR_SLOT_HELMET, InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE, InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS, InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS};

    public static void register() {
        AttackEntityCallback.EVENT.register((игрок, мир, рука, кто, попал) -> {
            BoryaEntity боря;
            block5: {
                block4: {
                    if (!(кто instanceof BoryaEntity)) break block4;
                    боря = (BoryaEntity)кто;
                    if (BoryaBag.можно(игрок)) break block5;
                }
                return InteractionResult.PASS;
            }
            if (!мир.isClientSide) {
                BoryaBag.открыть(игрок, боря);
            }
            return InteractionResult.SUCCESS;
        });
    }

    public static boolean можно(Player игрок) {
        return игрок.isShiftKeyDown() && игрок.getAbilities().instabuild && !игрок.isSpectator();
    }

    public static void открыть(Player игрок, BoryaEntity боря) {
        игрок.openMenu((MenuProvider)new SimpleMenuProvider((id, твой, кто) -> new BoryaBag(id, твой, боря), (Component)Component.literal((String)"Мешок Бори")));
    }

    public BoryaBag(int id, Inventory твой) {
        this(id, твой, (Container)new МешокБори(), (Container)new SimpleContainer(1), new ОкноБори.Броня(null), null);
    }

    public BoryaBag(int id, Inventory твой, BoryaEntity боря) {
        this(id, твой, боря.bag(), new Рука(боря), new ОкноБори.Броня(боря), боря);
    }

    private BoryaBag(int id, Inventory твой, Container мешок, Container рука, Container броня, BoryaEntity боря) {
        super(ТИП, id);
        int i;
        int i2;
        this.мешок = мешок;
        this.чей = боря;
        мешок.startOpen(твой.player);
        for (int ряд = 0; ряд < 3; ++ряд) {
            for (i2 = 0; i2 < 9; ++i2) {
                this.addSlot(new Slot(мешок, i2 + ряд * 9, 8 + i2 * 18, 18 + ряд * 18));
            }
        }
        this.addSlot(new Slot(рука, 0, -30, 18));
        for (i = 0; i < 4; ++i) {
            this.addSlot(new Своё(броня, i, -30, 48 + i * 18, СИЛУЭТ_БРОНИ[i]));
        }
        for (i = 0; i < МешокБори.В_ОКНЕ.length; ++i) {
            this.addSlot(new Своё(мешок, МешокБори.В_ОКНЕ[i], 8 + i * 18, 72, МешокБори.контур(МешокБори.В_ОКНЕ[i])));
        }
        this.addSlot(new Своё(мешок, 35, 8, 90, МешокБори.контур(35)));
        this.addSlot(new Своё(мешок, 36, 26, 90, МешокБори.контур(36)));
        for (i = 0; i < МешокБори.ЗАПАСНЫЕ.length; ++i) {
            this.addSlot(new Своё(мешок, МешокБори.ЗАПАСНЫЕ[i], 8 + (2 + i) * 18, 90, МешокБори.контур(МешокБори.ЗАПАСНЫЕ[i])));
        }
        int вниз = 18;
        for (int ряд = 0; ряд < 3; ++ряд) {
            for (int i3 = 0; i3 < 9; ++i3) {
                this.addSlot(new Slot((Container)твой, i3 + ряд * 9 + 9, 8 + i3 * 18, 103 + вниз + ряд * 18));
            }
        }
        for (i2 = 0; i2 < 9; ++i2) {
            this.addSlot(new Slot((Container)твой, i2, 8 + i2 * 18, 161 + вниз));
        }
    }

    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = (Slot)this.slots.get(index);
        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack s = slot.getItem();
        ItemStack было = s.copy();
        if (index < БОРИНЫХ ? !this.moveItemStackTo(s, БОРИНЫХ, this.slots.size(), true) : !this.moveItemStackTo(s, 0, 27, false)) {
            return ItemStack.EMPTY;
        }
        if (s.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return было;
    }

    public boolean stillValid(Player player) {
        return this.чей == null || this.чей.isAlive() && player.distanceToSqr((Entity)this.чей) <= 64.0 && player.getAbilities().instabuild;
    }

    public void removed(Player player) {
        super.removed(player);
        this.мешок.stopOpen(player);
    }

    private static final class Рука
    implements Container {
        private final BoryaEntity боря;

        Рука(BoryaEntity боря) {
            this.боря = боря;
        }

        public int getContainerSize() {
            return 1;
        }

        public boolean isEmpty() {
            return this.боря.getMainHandItem().isEmpty();
        }

        public ItemStack getItem(int i) {
            return this.боря.getMainHandItem();
        }

        public ItemStack removeItem(int i, int сколько) {
            ItemStack вРуке = this.боря.getMainHandItem();
            if (вРуке.isEmpty() || сколько <= 0) {
                return ItemStack.EMPTY;
            }
            ItemStack взял = вРуке.split(сколько);
            if (вРуке.isEmpty()) {
                this.боря.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            }
            return взял;
        }

        public ItemStack removeItemNoUpdate(int i) {
            ItemStack вРуке = this.боря.getMainHandItem();
            this.боря.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            return вРуке;
        }

        public void setItem(int i, ItemStack s) {
            this.боря.setItemInHand(InteractionHand.MAIN_HAND, s);
            this.боря.setDropChance(EquipmentSlot.MAINHAND, 2.0f);
        }

        public void setChanged() {
        }

        public boolean stillValid(Player player) {
            return true;
        }

        public void clearContent() {
            this.боря.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        }
    }

    private static final class Своё
    extends Slot {
        private final ResourceLocation контур;

        Своё(Container ящик, int место, int x, int y, ResourceLocation контур) {
            super(ящик, место, x, y);
            this.контур = контур;
        }

        public boolean mayPlace(ItemStack s) {
            return this.container.canPlaceItem(this.getContainerSlot(), s);
        }

        public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
            return this.контур == null ? null : Pair.of(InventoryMenu.BLOCK_ATLAS, this.контур);
        }
    }
}

