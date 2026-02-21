package org.infpancakefactory.ccb.tweaks.field.resourcelocation;

import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationParse;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;

public class ModResourceLocation {
    public static Object SQUAREFUL_HELPER;
    public static Object RELEASE_MOUSE;

    static {
         SQUAREFUL_HELPER = ResourceLocationParse.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "screen/squarefulhelper");
         RELEASE_MOUSE = ResourceLocationParse.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "releasemouse");
    }
}
