package org.infpancakefactory.ccb.tweaks.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static AutoSettingConfig CONFIG = new AutoSettingConfig();

    //public static final ModConfigSpec.BooleanValue VANILLA_ZOMBIE_MAX_HEALTH_ENABLED = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.vanilla_zombie_max_health").define("vanilla_zombie_max_health_enabled", true);
    //? if (neoforge || legacyforge) && <=1.21.1
    public static final ModConfigSpec.BooleanValue VANILLA_STRING_TRIPWIRE_HOOK_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("vanilla_string_tripwire_hook_enabled", true);
    //public static final ModConfigSpec.ConfigValue<String> SERVER_BRAND = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.server_brand").define("server_brand", "neoforge");
    public static final ModConfigSpec.ConfigValue<String> SERVER_BRAND = CONFIG.createConfigValueWithCCBTranslation("server_brand", "neoforge");

    public static final boolean CONFIG_END = CONFIG.end();
}
