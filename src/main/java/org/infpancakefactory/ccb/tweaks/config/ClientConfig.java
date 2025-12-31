package org.infpancakefactory.ccb.tweaks.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.infpancakefactory.ccb.tweaks.Platform;

public class ClientConfig {
    public static final AutoSettingConfig CONFIG = new AutoSettingConfig();

    public static final ModConfigSpec.BooleanValue NO_FOG_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("no_fog",false);
    public static final ModConfigSpec.BooleanValue FULL_BRIGHT_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("full_bright", false);
    public static final ModConfigSpec.BooleanValue RELEASE_MOUSE_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("release_mouse_enabled", false);

    public static final ModConfigSpec.BooleanValue ALLOW_SQUAREFUL_HELPER_USES = CONFIG.createConfigBooleanValueWithCCBTranslaton("allow_squareful_helper_uses", false);

    public static final ModConfigSpec.ConfigValue<String> CLIENT_BRAND = CONFIG.createConfigValueWithCCBTranslation("client_brand", Platform.INSTANCE.loader());

    public static final boolean CONFIG_END = CONFIG.end();
}
