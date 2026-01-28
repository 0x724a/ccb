package org.infpancakefactory.ccb.tweaks.config;
//? neoforge || (>= 1.20.2 && fabric) {
import net.neoforged.neoforge.common.ModConfigSpec;
//? } else
//import net.minecraftforge.common.ForgeConfigSpec;
import org.infpancakefactory.ccb.tweaks.api.Platform;

public class ClientConfig {
    public static final AutoSettingConfig CONFIG = new AutoSettingConfig();
    //? neoforge || (>= 1.20.2 && fabric) {
    public static final ModConfigSpec.BooleanValue NO_FOG_ENABLED;
    public static final ModConfigSpec.BooleanValue FULL_BRIGHT_ENABLED;
    public static final ModConfigSpec.BooleanValue RELEASE_MOUSE_ENABLED;
    //? < 1.21.11
    public static final ModConfigSpec.BooleanValue UNLOCK_MODEL_ROTATION;
    public static final ModConfigSpec.BooleanValue ALLOW_SQUAREFUL_HELPER_USES;
    public static final ModConfigSpec.ConfigValue<String> CLIENT_BRAND;
    //? } else {

    /*public static final ForgeConfigSpec.BooleanValue NO_FOG_ENABLED;
    public static final ForgeConfigSpec.BooleanValue FULL_BRIGHT_ENABLED;
    public static final ForgeConfigSpec.BooleanValue RELEASE_MOUSE_ENABLED;
    public static final ForgeConfigSpec.BooleanValue UNLOCK_MODEL_ROTATION;
    public static final ForgeConfigSpec.BooleanValue ALLOW_SQUAREFUL_HELPER_USES;
    public static final ForgeConfigSpec.ConfigValue<String> CLIENT_BRAND;

    *///? }
    public static final boolean CONFIG_END;

    static {
        NO_FOG_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("no_fog",false);
        FULL_BRIGHT_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("full_bright", false);
        RELEASE_MOUSE_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("release_mouse_enabled", false);
        //? < 1.21.11
        UNLOCK_MODEL_ROTATION = CONFIG.createConfigBooleanValueWithCCBTranslaton("unlock_model_rotation", false);

        ALLOW_SQUAREFUL_HELPER_USES = CONFIG.createConfigBooleanValueWithCCBTranslaton("allow_squareful_helper_uses", false);
        CLIENT_BRAND = CONFIG.createConfigValueWithCCBTranslation("client_brand", Platform.INSTANCE.loader());
        CONFIG_END = CONFIG.end();
    }
}
