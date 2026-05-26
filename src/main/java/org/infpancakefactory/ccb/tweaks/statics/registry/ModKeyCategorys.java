package org.infpancakefactory.ccb.tweaks.statics.registry;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.cross.registry.keymapping.RegistryKeyCategory;

public class ModKeyCategorys {
    public static RegistryKeyCategory register;
    public static RegistryKeyCategory.CategoryIn CATEGORY_CCBTWEAKS;
    static {
        if (Platform.INSTANCE.isClientSide()) {
            register = new RegistryKeyCategory();
            CATEGORY_CCBTWEAKS = register.add(RegistryKeyCategory.builder(CommonEntrypoint.MOD_ID).add("mod").add("category").build());
        }
    }
}
