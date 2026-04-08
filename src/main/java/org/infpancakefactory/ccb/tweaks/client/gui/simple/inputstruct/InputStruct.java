package org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct;

import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.UpdateLogic;

public class InputStruct<T, E> {
    public T configValue;
    public String id;
    public Component translateName;
    public Component tooltipTranslateName;
    public String[] tag;

/*        public OnPress onPress;
    public CreateNarration createNarration;*/

    public InputStruct(String id, T configValue, Component translateName, Component tooltipTranslateName, String[] tag, UpdateLogic<T, E> updateLogic) {
        this.configValue = configValue;
        this.id = id;
        this.translateName = translateName;
        this.tooltipTranslateName = tooltipTranslateName;
        this.tag = tag;
    }

    public static <T, E> InputStruct<T, E> of(String id, T configValue, Component translateName, Component tooltipTranslateName, String[] tag, UpdateLogic<T, E> updateLogic) {
        return new InputStruct<>(id, configValue, translateName, tooltipTranslateName, tag, updateLogic);
    }

    public String[] getTag() {
        return tag;
    }

    public Component getTranslateName() {
        return translateName;
    }

    public Component getTooltipTranslateName() {
        return tooltipTranslateName;
    }

    public String getId() {
        return id;
    }

    public T getConfigValue() {
        return configValue;
    }

    public void setConfigValue(T configValue) {
        this.configValue = configValue;
    }
}
