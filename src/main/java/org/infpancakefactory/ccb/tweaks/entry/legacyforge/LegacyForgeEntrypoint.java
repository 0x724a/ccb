//? legacyforge {
/*package org.infpancakefactory.ccb.tweaks.entry.legacyforge;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
//? >=1.19.2
import net.minecraftforge.client.ConfigScreenHandler;
//? <1.19
//import net.minecraftforge.client.ConfigGuiHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.config.ConfigScreen;
import org.infpancakefactory.ccb.tweaks.statics.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModCommands;
import org.infpancakefactory.ccb.tweaks.statics.loader.LegacyForgeRegistry;
import org.infpancakefactory.ccb.tweaks.statics.loader.LegacyForgeRegistry;

@Mod(CommonEntrypoint.MOD_ID)
public class LegacyForgeEntrypoint {

    //? >=1.19
    public static final ConfigScreenHandler.ConfigScreenFactory FACTORY = new ConfigScreenHandler.ConfigScreenFactory(LegacyForgeEntrypoint::openScreen);
    //? <1.19
    //public static final ConfigGuiHandler.ConfigGuiFactory FACTORY = new ConfigGuiHandler.ConfigGuiFactory(LegacyForgeEntrypoint::openScreen);
    public LegacyForgeEntrypoint() {
        CommonEntrypoint.init();
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, "ccbtweaks-common.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, "ccbtweaks-client.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, "ccbtweaks_squarefulhelper-client.toml");
        if (FMLLoader.getDist() != Dist.DEDICATED_SERVER) {
            ModLoadingContext
                    .get()
                    .registerExtensionPoint(FACTORY.getClass(), () -> FACTORY);
        }
        LegacyForgeRegistry.registry(FMLJavaModLoadingContext.get().getModEventBus());
    }

    public static Screen openScreen(Minecraft mc, Screen now) {
        return new ConfigScreen(now);
    }
}
*///?}