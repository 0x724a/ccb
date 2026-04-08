package org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct;

import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.UpdateLogic;

public class InputSturctString<E> extends InputStruct<String, E> {

    public InputSturctString(String id, String configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<String, E> updateLogic) {
        super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
    }
}
