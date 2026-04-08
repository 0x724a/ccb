package org.infpancakefactory.ccb.tweaks.client.gui.simple;

import net.minecraft.network.chat.MutableComponent;

import java.util.function.Supplier;

public interface CreateNarration {
    MutableComponent createNarrationMessage(Supplier<MutableComponent> messageSupplier);
}
