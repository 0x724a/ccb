package org.infpancakefactory.ccb.tweaks.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.infpancakefactory.ccb.tweaks.clientonly.ReleaseMouse;

public class ClientConfig {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue NO_FOG_ENABLED = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.no_fog").define("no_fog", false);
    public static final ModConfigSpec.BooleanValue FULL_BRIGHT_ENABLED = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.full_bright").define("full_bright", false);
    public static final ModConfigSpec.BooleanValue RELEASE_MOUSE_ENABLED = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.release_mouse_enabled").comment("Release Mouse Enabled", "Press " + ReleaseMouse.KEYMAPPING_RELEASE_MOUSE.get().getName() + "to Release Mouse").define("release_mouse_enabled", false);


    public static final ModConfigSpec.ConfigValue<String> CLIENT_BRAND = BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings.client_brand").define("client_brand", "neoforge");

    public static final ModConfigSpec CONFIG = BUILDER.build();
}
