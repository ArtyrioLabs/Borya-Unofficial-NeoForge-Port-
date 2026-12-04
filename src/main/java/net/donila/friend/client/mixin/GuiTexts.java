/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.client.gui.Gui
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package net.donila.friend.client.mixin;

import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(value=EnvType.CLIENT)
@Mixin(value={Gui.class})
public interface GuiTexts {
    @Accessor(value="toolHighlightTimer")
    public int mcfriend$таймерИмени();

    @Accessor(value="lastToolHighlight")
    public ItemStack mcfriend$предметИмени();

    @Accessor(value="overlayMessageTime")
    public int mcfriend$таймерСтроки();
}

