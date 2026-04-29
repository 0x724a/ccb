package org.infpancakefactory.ccb.tweaks.statics.field;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.cross.united.minecraft.ResourceLocationIn;

public class ModFieldRLAndTranslateKey {
    public static ResourceLocationIn SQUAREFUL_HELPER;
    public static ResourceLocationIn RELEASE_MOUSE;

    static {
        SQUAREFUL_HELPER = ResourceLocationIn.create(CommonEntrypoint.MOD_ID, "screen/squarefulhelper");
        RELEASE_MOUSE = ResourceLocationIn.create(CommonEntrypoint.MOD_ID, "releasemouse");
    }

    public static final String HUD_ACTIONS = "key.category.ccbtweaks.hudactions";
    public static final String SQUAREFUL_HELPER_OPEN = "key.category.ccbtweaks.squarefulhelper.open";
}
