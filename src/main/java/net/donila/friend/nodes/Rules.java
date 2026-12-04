/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.item.DiggerItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.ShearsItem
 *  net.minecraft.world.item.SwordItem
 *  net.minecraft.world.food.FoodProperties
 *  net.minecraft.world.food.FoodProperties.PossibleEffect
 *  net.minecraft.core.component.DataComponents
 */
package net.donila.friend.nodes;

import java.util.function.Predicate;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.core.component.DataComponents;

final class Rules {
    static final String ЛИШНЕЕ = "лишнее";
    static final String ЕДА = "еда";
    static final String СЪЕДОБНАЯ_ЕДА = "съедобная еда";
    static final String ОТРАВА = "отрава";
    static final String ИНСТРУМЕНТ = "инструмент";
    static final String ЧТО_НИБУДЬ = "что-нибудь";

    private Rules() {
    }

    static Predicate<ItemStack> of(String name) {
        return switch (name) {
            case ЛИШНЕЕ -> stack -> !Rules.mine(stack);
            case ЕДА -> stack -> stack.has(DataComponents.FOOD);
            case СЪЕДОБНАЯ_ЕДА -> stack -> stack.has(DataComponents.FOOD) && !Rules.poisons(stack);
            case ОТРАВА -> Rules::poisons;
            case ИНСТРУМЕНТ -> Rules::tool;
            case ЧТО_НИБУДЬ -> stack -> !stack.isEmpty();
            default -> throw new IllegalArgumentException("правила «" + name + "» мод не знает");
        };
    }

    private static boolean poisons(ItemStack stack) {
        FoodProperties food = (FoodProperties)stack.get(DataComponents.FOOD);
        if (food == null) {
            return false;
        }
        for (FoodProperties.PossibleEffect chance : food.effects()) {
            if (((MobEffect)chance.effect().getEffect().value()).isBeneficial()) continue;
            return true;
        }
        return false;
    }

    private static boolean tool(ItemStack stack) {
        return stack.getItem() instanceof DiggerItem || stack.getItem() instanceof SwordItem || stack.getItem() instanceof ShearsItem;
    }

    private static boolean mine(ItemStack stack) {
        return Rules.tool(stack) || stack.has(DataComponents.FOOD);
    }
}

