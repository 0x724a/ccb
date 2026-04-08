package org.infpancakefactory.ccb.tweaks.client.gui.simple;

import net.minecraft.client.gui.components.AbstractButton;

public interface OnPress<T extends AbstractButton> {
    void onPress(T button);
}
