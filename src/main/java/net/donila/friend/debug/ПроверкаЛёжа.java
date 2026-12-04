/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.animal.Animal
 *  net.minecraft.world.entity.monster.Husk
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.level.levelgen.Heightmap.Types
 *  net.minecraft.server.level.ServerLevel
 */
package net.donila.friend.debug;

import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.debug.Проверка;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.server.level.ServerLevel;

final class ПроверкаЛёжа {
    static final int X = -48;
    static final int Z = -240;
    static final List<Проверка.Пункт> ПУНКТЫ = List.of(new Проверка.Пункт("Без сознания: лежит, как упал", "Боря без сознания у тебя под ногами, в 10 блоках за ним стоит кадавр: это он его уложил. У тебя в руке 3 алмаза и доски. Брось Боре алмаз и пару досок, ударь его пару раз, походи вокруг. Потом напиши /боря очнись.", "Пока лежит, тело и голова не поворачиваются ни к кадавру, ни на брошенное, ни на тебя. Руки и ноги не покачиваются. Алмаз и доски лежат рядом, он их не подбирает. Очнулся: кадавр пропадает, Боря встаёт, оглядывается как обычно и подбирает алмаз.", ПроверкаЛёжа::лёжа));

    private ПроверкаЛёжа() {
    }

    private static int земля(ServerLevel мир, int x, int z) {
        мир.getChunk(x >> 4, z >> 4);
        return мир.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
    }

    private static Проверка.Сцена лёжа(Проверка.Сцена с) {
        ServerLevel мир = с.мир;
        int y = ПроверкаЛёжа.земля(мир, -45, -240);
        с.наМесте(new BlockPos(-45, y, -240), 90.0f);
        for (Animal зверь : мир.getEntitiesOfClass(Animal.class, new AABB(-72.0, (double)(y - 16), -264.0, -24.0, (double)(y + 16), -216.0))) {
            зверь.discard();
        }
        с.ты.getInventory().setItem(с.ты.getInventory().selected, new ItemStack((ItemLike)Items.DIAMOND, 3));
        с.ты.getInventory().add(new ItemStack((ItemLike)Items.OAK_PLANKS, 16));
        Husk[] кадавры = new Husk[]{null};
        return с.потом(б -> б.teleportTo(-47.5, ПроверкаЛёжа.земля(мир, -48, -240), -239.5)).когда(б -> кадавры[0] != null && !б.погиб(), б -> {
            кадавры[0].discard();
            McFriend.LOGGER.info("ПРОВЕРКА | лёжа: очнулся — кадавр прочь");
        }).через(20, б -> {
            Husk кадавр = (Husk)EntityType.HUSK.create((Level)мир);
            if (кадавр == null) {
                return;
            }
            кадавры[0] = кадавр;
            кадавр.moveTo(-57.5, (double)ПроверкаЛёжа.земля(мир, -58, -240), -239.5, 270.0f, 0.0f);
            кадавр.setNoAi(true);
            кадавр.setSilent(true);
            мир.addFreshEntity((Entity)кадавр);
            б.setHealth(1.0f);
            б.hurt(б.damageSources().mobAttack((LivingEntity)кадавр), 100.0f);
            McFriend.LOGGER.info("ПРОВЕРКА | лёжа: кадавр уложил Борю, без сознания {}", (Object)б.погиб());
        });
    }
}

