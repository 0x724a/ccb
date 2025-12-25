package org.infpancakefactory.ccb.tweaks;

//? fabric {
/*import dev.spagurder.modtemplate.fabric.FabricPlatformImpl;*/
//?}
//? neoforge {
import org.infpancakefactory.ccb.tweaks.neoforge.NeoforgePlatformImpl;
//?}

public interface Platform {

/*    //? fabric {
    Platform INSTANCE = new FabricPlatformImpl();
    //?}
    //? neoforge {
    *//*Platform INSTANCE = new NeoforgePlatformImpl();
    *//*//?}*/


    boolean isModLoaded(String modid);
    String loader();

}
