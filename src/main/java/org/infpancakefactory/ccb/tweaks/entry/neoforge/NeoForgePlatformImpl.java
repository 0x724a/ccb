//? if neoforge {
package org.infpancakefactory.ccb.tweaks.entry.neoforge;


import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import org.infpancakefactory.ccb.tweaks.Platform;
import net.neoforged.fml.ModList;

public class NeoForgePlatformImpl implements Platform {

    @Override
    public boolean isModLoaded(String modid) {
        return ModList.get().isLoaded(modid);
    }

    @Override
    public String loader() {
        return "neoforge";
    }

    @Override
    public boolean isClientSide() {
        //? <1.21.11
        return FMLEnvironment.dist == Dist.CLIENT;
        //? >= 1.21.11
        //return FMLEnvironment.getDist().isClient();
    }

}
//? }