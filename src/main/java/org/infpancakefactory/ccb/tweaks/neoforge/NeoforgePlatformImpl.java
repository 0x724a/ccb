package org.infpancakefactory.ccb.tweaks.neoforge;

//? neoforge {
import org.infpancakefactory.ccb.tweaks.Platform;
import net.neoforged.fml.ModList;

public class NeoforgePlatformImpl implements Platform {

    @Override
    public boolean isModLoaded(String modid) {
        return ModList.get().isLoaded(modid);
    }

    @Override
    public String loader() {
        return "neoforge";
    }

}
//?}