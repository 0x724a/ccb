package org.infpancakefactory.ccb.tweaks.field.var;

import org.infpancakefactory.ccb.tweaks.config.ClientConfig;

public class FeatureFlag {
    public boolean ifHudActionsEnabled() {
        return ClientConfig.RELEASE_MOUSE_ENABLED.get();
    }
}
