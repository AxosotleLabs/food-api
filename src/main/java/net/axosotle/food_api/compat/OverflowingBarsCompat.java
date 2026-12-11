package net.axosotle.food_api.compat;

import fuzs.overflowingbars.client.gui.RowCountRenderer;
import net.minecraft.client.gui.GuiGraphics;
//? if <1.21.6
import net.minecraft.client.Minecraft;

public final class OverflowingBarsCompat {
    private OverflowingBarsCompat() {
    }

    public static void drawRowCount(GuiGraphics guiGraphics, int x, int y, int currentFood) {
        RowCountRenderer.drawBarRowCount(guiGraphics, x, y, currentFood, true, 20/*? if <1.21.6 {*/, Minecraft.getInstance().font/*?}*/);
    }
}
