package org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct;

import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.UpdateLogic;

public class InputSturctInteger<E> extends InputStruct<Integer, E> {

    public InputSturctInteger(String id, Integer configValue, Component descriptionTranslateName, Component translateName, String[] tag, UpdateLogic<Integer, E> updateLogic) {
        super(id, configValue, descriptionTranslateName, translateName, tag, updateLogic);
    }
}
