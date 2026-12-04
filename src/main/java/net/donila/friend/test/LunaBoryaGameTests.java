package net.donila.friend.test;

import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.talk.Lines;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("mcfriend")
@PrefixGameTestTemplate(false)
public class LunaBoryaGameTests {

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void lunaSpawnsAndTicks(GameTestHelper helper) {
        BoryaEntity luna = helper.spawnWithNoFreeWill(ModEntities.BORYA, new BlockPos(2, 2, 2));
        if (luna == null || !luna.isAlive()) {
            helper.fail("Failed to spawn BoryaEntity (Luna)");
            return;
        }
        if (Lines.все(Lines.БОЙ_ЗАМЕТИЛ).isEmpty()) {
            helper.fail("Borya/Luna dialogue lines did not load");
            return;
        }
        helper.runAfterDelay(40, () -> {
            if (!luna.isAlive()) {
                helper.fail("Luna died during 40-tick idle simulation");
            } else {
                helper.succeed();
            }
        });
    }
}
