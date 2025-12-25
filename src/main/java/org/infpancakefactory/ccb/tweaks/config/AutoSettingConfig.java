package org.infpancakefactory.ccb.tweaks.config;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class AutoSettingConfig {
    public List<ModConfigSpec.ConfigValue<?>> configList = new CopyOnWriteArrayList<>();
    public List<ModConfigSpec.BooleanValue> booleanConfigList = new CopyOnWriteArrayList<>();

    public final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public ModConfigSpec.ConfigValue<String> createConfigValue(final String translation, final String path, final String defineValue) {
        var c = BUILDER.translation(translation).define(path, "neoforge");
        configList.add(c);
        return c;
    }
    public ModConfigSpec.ConfigValue<String> createConfigValueWithCCBTranslation(final String path, final String defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).define(path, defineValue);
        configList.add(c);
        return c;
    }
    public ModConfigSpec.BooleanValue createConfigBooleanValue(final String translation, final String path, final boolean defineValue) {
        var c= BUILDER.translation(translation).define(path, defineValue);
        configList.add(c);
        booleanConfigList.add(c);
        return c;
    }
    public ModConfigSpec.BooleanValue createConfigBooleanValueWithCCBTranslaton(final String path, final boolean defineValue) {
        var c= BUILDER.translation("tweaks.ccb.org.infpancakefactory.settings."+ path).comment(path).define(path, defineValue);
        configList.add(c);
        booleanConfigList.add(c);
        return c;
    }

    public ModConfigSpec CONFIG;

    public boolean end() {
        CONFIG = BUILDER.build();
        return true;
    }
}
