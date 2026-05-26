package org.infpancakefactory.ccb.tweaks.entry.neoforge;

//? neoforge {

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.infpancakefactory.ccb.tweaks.statics.loader.NeoForgeRegistry;


@Mod(CommonEntrypoint.MOD_ID)
public class NeoforgeEntrypoint {
    public NeoforgeEntrypoint(ModContainer container, IEventBus bus) {
        CommonEntrypoint.init();
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-common.toml");
        NeoForgeRegistry.registry(container, bus);
    }
}
//?}