package org.infpancakefactory.ccb.tweaks.api.config;

//? minecraft: >= 1.20.2 && !legacyforge
import net.neoforged.neoforge.common.ModConfigSpec;
//? legacyforge || < 1.20.2
//import net.minecraftforge.common.ForgeConfigSpec;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConfigCreater {
    public List<ConfigValue<?>> configNameDefaultList = new CopyOnWriteArrayList<>();
    public List<ConfigValue<Boolean>> configNameBooeanList = new CopyOnWriteArrayList<>();
    public List<ConfigValue<String>> configNameStringList = new CopyOnWriteArrayList<>();

    //? minecraft: >= 1.20.2 && !legacyforge {
    public final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public <T> ConfigValue<T> configListAdd(final ConfigValue<T> t) {
    //? } legacyforge || (fabric && <1.20.2) {
    /*public final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public <T> ConfigValue<T> configListAdd(final ConfigValue<T> t) {
    *///? }
        configNameDefaultList.add(t);
        if (t.get() instanceof Boolean) {
            configNameBooeanList.add((ConfigValue<Boolean>) t);
        }
        return t;
    }

    public String getConfigValueCCBTranslation(final String path) {
        return "tweaks.ccb.org.infpancakefactory.settings." + path;
    }

    //? minecraft: >= 1.20.2 && !legacyforge
    public ModConfigSpec CONFIG;
    //? legacyforge || (fabric && <1.20.2)
    //public ForgeConfigSpec CONFIG;

    public boolean end() {
        CONFIG = BUILDER.build();
        return true;
    }

    public static class ConfigValue<T> {

        //? minecraft: >= 1.20.2 && !legacyforge
        ModConfigSpec.ConfigValue<T> value;
        //? legacyforge || (fabric && <1.20.2)
        //ForgeConfigSpec.ConfigValue<T> value;

//? minecraft: >= 1.20.2 && !legacyforge {
        
        public ConfigValue(ModConfigSpec.ConfigValue<T> value) {
            this.value = value;
        }

        public ModConfigSpec.ConfigValue<T> getConfig() {
            return value;
        }

        public ModConfigSpec.Builder next() {
            return value.next();
        }


        //? minecraft: < 1.20.2
        /*public ConfigValue(ForgeConfigSpec.ConfigValue<T> value) {*/
            /*this.value = value;
        }

        public ForgeConfigSpec.ConfigValue<T> getConfig() {
            return value;
        }

        public ForgeConfigSpec.Builder next() {
            return value.next();
        }
*/
        //? }


        public void setValue(T value) {
            this.value.set(value);
        }

        public T get() {
            return value.get();
        }

        public List<String> getPaths() {
            return value.getPath();
        }

        public String getConfigName() {
            return value.getPath().get(value.getPath().size() - 1);
        }

        public void save() {
            value.save();
        }
    }

}
