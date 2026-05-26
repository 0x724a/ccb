package org.infpancakefactory.ccb.tweaks.statics.config;
//? neoforge || (>= 1.20.2 && fabric) {
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
//? } else {
/*import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;
*///? }
import org.infpancakefactory.ccb.tweaks.Platform;

public class ClientConfig {
    public static final AutoSettingConfig CONFIG = new AutoSettingConfig();

    public static final BooleanValue NO_FOG_ENABLED;
    public static final BooleanValue FULL_BRIGHT_ENABLED;
    public static final BooleanValue RELEASE_MOUSE_ENABLED;
    public static final BooleanValue HUD_ACTIONS_ENABLED;
    //? < 1.21.11
    public static final BooleanValue UNLOCK_MODEL_ROTATION;
    public static final BooleanValue ALLOW_SQUAREFUL_HELPER_USES;
    //? >= 26.1 {
    /*public static final BooleanValue OLD_BABY_COW;
    *///? }
    public static final ConfigValue<String> CLIENT_BRAND;

    public static final boolean CONFIG_END;

    static {
        NO_FOG_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("no_fog",false);
        FULL_BRIGHT_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("full_bright", false);
        RELEASE_MOUSE_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("release_mouse_enabled", false);
        HUD_ACTIONS_ENABLED = CONFIG.createConfigBooleanValueWithCCBTranslaton("hud_actions_enabled", false);

        //? < 1.21.11
        UNLOCK_MODEL_ROTATION = CONFIG.createConfigBooleanValueWithCCBTranslaton("unlock_model_rotation", false);

        //? >= 26.1 {
        /*OLD_BABY_COW = CONFIG.createConfigBooleanValueWithCCBTranslaton("old_baby_cow", false);
        *///? }

        ALLOW_SQUAREFUL_HELPER_USES = CONFIG.createConfigBooleanValueWithCCBTranslaton("allow_squareful_helper_uses", false);
        CLIENT_BRAND = CONFIG.createConfigValueWithCCBTranslation("client_brand", Platform.INSTANCE.loader());
        CONFIG_END = CONFIG.end();
    }
}
