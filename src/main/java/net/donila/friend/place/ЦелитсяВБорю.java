/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.event.player.PlayerBlockBreakEvents
 *  net.donila.friend.compat.fabric.fabric.api.event.player.UseBlockCallback
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.server.level.ServerLevel
 */
package net.donila.friend.place;

import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.compat.fabric.fabric.api.event.player.PlayerBlockBreakEvents;
import net.donila.friend.compat.fabric.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.server.level.ServerLevel;

public final class ЦелитсяВБорю {
    private ЦелитсяВБорю() {
    }

    public static void register() {
        UseBlockCallback.EVENT.register((игрок, мир, рука, куда) -> {
            ServerLevel сервер;
            block4: {
                block3: {
                    if (мир.isClientSide || !(мир instanceof ServerLevel)) break block3;
                    сервер = (ServerLevel)мир;
                    if (игрок.getItemInHand(рука).getItem() instanceof BlockItem) break block4;
                }
                return InteractionResult.PASS;
            }
            BlockPos клетка = сервер.getBlockState(куда.getBlockPos()).canBeReplaced() ? куда.getBlockPos() : куда.getBlockPos().relative(куда.getDirection());
            for (BoryaEntity боря : сервер.getEntitiesOfClass(BoryaEntity.class, new AABB(клетка))) {
                боря.целишьсяВ(клетка);
            }
            return InteractionResult.PASS;
        });
        PlayerBlockBreakEvents.AFTER.register((мир, игрок, где, что, блок) -> {
            if (мир instanceof ServerLevel) {
                ServerLevel сервер = (ServerLevel)мир;
                for (BoryaEntity боря : сервер.getEntitiesOfClass(BoryaEntity.class, new AABB(где).inflate(2.0))) {
                    боря.сломалРядом(где);
                }
            }
        });
    }
}

