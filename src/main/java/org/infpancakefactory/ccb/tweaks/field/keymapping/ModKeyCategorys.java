package org.infpancakefactory.ccb.tweaks.field.keymapping;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.auto.registry.keymapping.RegistryKeyCategory;
import org.infpancakefactory.ccb.tweaks.field.languagekey.ModLanguageKey;
import org.infpancakefactory.ccb.tweaks.field.resourcelocation.ModResourceLocation;

public class ModKeyCategorys {
    public static RegistryKeyCategory register = new RegistryKeyCategory();
    public static final RegistryKeyCategory.CategoryIn CATEGORY_CCBTWEAKS;
    static {
        CATEGORY_CCBTWEAKS = register.add(RegistryKeyCategory.builder(CommonEntrypoint.MOD_ID).add("mod").add("category").build());
    }
}
