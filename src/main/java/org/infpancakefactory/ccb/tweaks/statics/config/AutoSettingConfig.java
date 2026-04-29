package org.infpancakefactory.ccb.tweaks.statics.config;

//? neoforge || (>= 1.20.2 && fabric) {
/*import net.neoforged.neoforge.common.ModConfigSpec;
*///? } else
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class AutoSettingConfig {
    //? neoforge || (>= 1.20.2 && fabric) {
    /*public List<ModConfigSpec.ConfigValue<?>> configNameDefaultList = new CopyOnWriteArrayList<>();
    public List<ModConfigSpec.BooleanValue> booleanConfigList = new CopyOnWriteArrayList<>();

    public final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public ModConfigSpec.ConfigValue<String> createConfigValue(final String translation, final String path, final String defineValue) {
        var c = BUILDER.translation(translation).define(path, "neoforge");
        configNameDefaultList.add(c);
        return c;
    }
    public ModConfigSpec.ConfigValue<String> createConfigValueWithCCBTranslation(final String path, final String defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).define(path, defineValue);
        configNameDefaultList.add(c);
        return c;
    }
    public ModConfigSpec.BooleanValue createConfigBooleanValue(final String translation, final String path, final boolean defineValue) {
        var c= BUILDER.translation(translation).define(path, defineValue);
        configNameDefaultList.add(c);
        booleanConfigList.add(c);
        return c;
    }
    public ModConfigSpec.BooleanValue createConfigBooleanValueWithCCBTranslaton(final String path, final boolean defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).comment(path).define(path, defineValue);
        configNameDefaultList.add(c);
        booleanConfigList.add(c);
        return c;
    }

    public ModConfigSpec CONFIG;

    public boolean end() {
        CONFIG = BUILDER.build();
        return true;
    }
    *///? } else {
    public List<ForgeConfigSpec.ConfigValue<?>> configList = new CopyOnWriteArrayList<>();
    public List<ForgeConfigSpec.BooleanValue> booleanConfigList = new CopyOnWriteArrayList<>();

    public final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public ForgeConfigSpec.ConfigValue<String> createConfigValue(final String translation, final String path, final String defineValue) {
        var c = BUILDER.translation(translation).define(path, "neoforge");
        configList.add(c);
        return c;
    }
    public ForgeConfigSpec.ConfigValue<String> createConfigValueWithCCBTranslation(final String path, final String defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).define(path, defineValue);
        configList.add(c);
        return c;
    }
    public ForgeConfigSpec.BooleanValue createConfigBooleanValue(final String translation, final String path, final boolean defineValue) {
        var c= BUILDER.translation(translation).define(path, defineValue);
        configList.add(c);
        booleanConfigList.add(c);
        return c;
    }
    public ForgeConfigSpec.BooleanValue createConfigBooleanValueWithCCBTranslaton(final String path, final boolean defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).comment(path).define(path, defineValue);
        configList.add(c);
        booleanConfigList.add(c);
        return c;
    }

    public ForgeConfigSpec CONFIG;

    public boolean end() {
        CONFIG = BUILDER.build();
        return true;
    }
    //? }
}
