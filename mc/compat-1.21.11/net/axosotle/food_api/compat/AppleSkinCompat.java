package net.axosotle.food_api.compat;

import net.minecraft.resources.Identifier;
import squeek.appleskin.helpers.TextureHelper;

public final class AppleSkinCompat {

    private AppleSkinCompat() {
    }

    public static Identifier getSaturationTexture() {
        return TextureHelper.MOD_ICONS;
    }
}
