package org.infpancakefactory.ccb.tweaks;

public class ModInstance {
    public final static ModInstance MOD_INSTANCE;

    static {
        MOD_INSTANCE = ModInstance.create(CommonEntrypoint.MOD_ID);
    }

    public static ModInstance create(String modId) {
        return new ModInstance(modId);
    }

    private ModInstance(String modId) {
        MOD_ID = modId;
    }

    public final String MOD_ID;
}
