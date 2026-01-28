package org.infpancakefactory.ccb.tweaks.constant.resourcelocation;

import org.infpancakefactory.ccb.api.general.resource.resourcelocation.CCBAPIResourceLocation;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;

public class ModResourceLocation {
    public static Object SQUAREFUL_HELPER;
    public static Object RELEASE_MOUSE;

    static {
         SQUAREFUL_HELPER = CCBAPIResourceLocation.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "screen/squarefulhelper");
         RELEASE_MOUSE = CCBAPIResourceLocation.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "releasemouse");
    }
}
