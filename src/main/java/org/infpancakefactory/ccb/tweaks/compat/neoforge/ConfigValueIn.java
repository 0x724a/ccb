package org.infpancakefactory.ccb.tweaks.compat.neoforge;

//? neoforge || (fabric && >=1.20.2)
//import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
//? legacyforge || (fabric && <1.20.2)
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;

public class ConfigValueIn<T> {
    ConfigValue<T> v;

    private ConfigValueIn(ConfigValue<T> spec) {
        this.v = spec;
    }

    public static <B>ConfigValueIn<B> of(ConfigValue<B> spec) {
        return new ConfigValueIn<>(spec);
    }

    public ConfigValue<T> get() {
        return v;
    }
}
