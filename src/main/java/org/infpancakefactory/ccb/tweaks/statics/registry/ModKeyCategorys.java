package org.infpancakefactory.ccb.tweaks.statics.registry;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.cross.registry.keymapping.RegistryKeyCategory;

public class ModKeyCategorys {
    public static RegistryKeyCategory register = new RegistryKeyCategory();
    public static final RegistryKeyCategory.CategoryIn CATEGORY_CCBTWEAKS;
    static {
        CATEGORY_CCBTWEAKS = register.add(RegistryKeyCategory.builder(CommonEntrypoint.MOD_ID).add("mod").add("category").build());
    }
}
