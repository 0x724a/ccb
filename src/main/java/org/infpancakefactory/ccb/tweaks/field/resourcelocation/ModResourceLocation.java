package org.infpancakefactory.ccb.tweaks.field.resourcelocation;

import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationIn;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationParse;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;

public class ModResourceLocation {
    public static ResourceLocationIn SQUAREFUL_HELPER;
    public static ResourceLocationIn RELEASE_MOUSE;

    static {
         SQUAREFUL_HELPER = ResourceLocationIn.create(CommonEntrypoint.MOD_ID, "screen/squarefulhelper");
         RELEASE_MOUSE = ResourceLocationIn.create(CommonEntrypoint.MOD_ID, "releasemouse");
    }
}
