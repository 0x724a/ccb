package org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct;

import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.UpdateLogic;

public class InputSturctBool<E> extends InputStruct<Boolean, E> {
    public InputSturctBool(String id, Boolean configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<Boolean, E> updateLogic) {
        super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
    }
}
