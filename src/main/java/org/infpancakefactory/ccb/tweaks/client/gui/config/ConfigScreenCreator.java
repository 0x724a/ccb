package org.infpancakefactory.ccb.tweaks.client.gui.config;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.compat.neoforge.BooleanValueIn;
import org.infpancakefactory.ccb.tweaks.compat.neoforge.IntValueIn;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.*;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct.InputSturctBool;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct.InputSturctInteger;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct.InputSturctString;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;

import java.util.Objects;

public class ConfigScreenCreator {
    public static class InputSturctStringConfigValue extends InputSturctString<BooleanValueIn> {

        public InputSturctStringConfigValue(String id, String configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<String, BooleanValueIn> updateLogic) {
            super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
        }
    }

    public static class InputSturctIntegerConfigValue extends InputSturctInteger<IntValueIn> {

        public InputSturctIntegerConfigValue(String id, Integer configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<Integer, IntValueIn> updateLogic) {
            super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
        }
    }


    public static class InputSturctBoolConfigValue extends InputSturctBool<BooleanValueIn> {
        public InputSturctBoolConfigValue(String id, Boolean configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<Boolean, BooleanValueIn> updateLogic) {
            super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
        }
    }

    public static SimpleScreen open() {
        var a = new SimpleScreen(
                Component.nullToEmpty("Config Screen"),
                Minecraft.getInstance().screen
        );
        String[] b = {"config"};
        ClientConfig.CONFIG.booleanConfigList.forEach(config -> {

            a.add(new InputSturctBoolConfigValue(
                    config.getPath().get(config.getPath().size() - 1),
                    config.get(),
                    Component.translatable(Objects.requireNonNull(config.getSpec().getTranslationKey())),
                    Component.translatable(config.getSpec().getTranslationKey() + ".tooltip"),
                    b,
                    (o, e) -> {
                        e.get().set(o);
                        e.get().save();
                    }
            ));
        });

        return a;
    }
}
