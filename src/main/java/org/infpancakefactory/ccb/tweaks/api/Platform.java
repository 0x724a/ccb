package org.infpancakefactory.ccb.tweaks.api;

//? fabric
//import org.infpancakefactory.ccb.tweaks.platform.fabric.FabricPlatformImpl;
//? neoforge
import org.infpancakefactory.ccb.tweaks.platform.neoforge.NeoForgePlatformImpl;
//? legacyforge
//import org.infpancakefactory.ccb.tweaks.platform.legacyforge.LegacyForgePlatformImpl;

public interface Platform {
    //? if fabric
    //Platform INSTANCE = new FabricPlatformImpl();

    //? if neoforge
    Platform INSTANCE = new NeoForgePlatformImpl();

    //? if legacyforge
    //Platform INSTANCE = new LegacyForgePlatformImpl();

    boolean isModLoaded(String modid);
    String loader();

    boolean isClientSide();
}
