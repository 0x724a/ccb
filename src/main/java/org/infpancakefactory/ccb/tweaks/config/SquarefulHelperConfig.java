package org.infpancakefactory.ccb.tweaks.config;

//? legacyforge
//import net.minecraftforge.common.ForgeConfigSpec;
//? !legacyforge
import net.neoforged.neoforge.common.ModConfigSpec;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.squareful.SquarefulSetup;

import java.util.List;

public class SquarefulHelperConfig {
    public static AutoSettingConfig CONFIG = new AutoSettingConfig();
    //? legacyforge {
    /*public static final ForgeConfigSpec.BooleanValue N0_MODEL_3D_LESS = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/model_3d_less", true);
    public static final ForgeConfigSpec.BooleanValue N1_GLASS_NO_HORIZONTAL_LINE = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/glass_no_horizontal_line", true);
    public static final ForgeConfigSpec.BooleanValue N2_FLOWER_ARMOR = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/flower_armor", true);
    public static final ForgeConfigSpec.BooleanValue N3_TINY_ITEM_FRAME = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/tiny_item_frame", true);
    public static final ForgeConfigSpec.BooleanValue N4_LIGHT_COLOR = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/light_color", true);
    public static final ForgeConfigSpec.BooleanValue N5_HOLLOW_SHULKER = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/hollow_shulker", true);
    public static final ForgeConfigSpec.BooleanValue N6_ALT_PAINTING = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/alt_pating", true);
    public static final ForgeConfigSpec.BooleanValue N7_MAIN_PACK_020501_OLD_POLISHED = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/main_pack_020501_old_polished", true);
*/
    //? } else {
    public static final ModConfigSpec.BooleanValue N0_MODEL_3D_LESS = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/model_3d_less", true);
    public static final ModConfigSpec.BooleanValue N1_GLASS_NO_HORIZONTAL_LINE = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/glass_no_horizontal_line", true);
    public static final ModConfigSpec.BooleanValue N2_FLOWER_ARMOR = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/flower_armor", true);
    public static final ModConfigSpec.BooleanValue N3_TINY_ITEM_FRAME = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/tiny_item_frame", true);
    public static final ModConfigSpec.BooleanValue N4_LIGHT_COLOR = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/light_color", true);
    public static final ModConfigSpec.BooleanValue N5_HOLLOW_SHULKER = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/hollow_shulker", true);
    public static final ModConfigSpec.BooleanValue N6_ALT_PAINTING = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/alt_pating", true);
    public static final ModConfigSpec.BooleanValue N7_MAIN_PACK_020501_OLD_POLISHED = CONFIG.createConfigBooleanValueWithCCBTranslaton("squarefulhelper/main_pack_020501_old_polished", true);
    //? }
    public static final boolean CONFIG_END = CONFIG.end();
}
