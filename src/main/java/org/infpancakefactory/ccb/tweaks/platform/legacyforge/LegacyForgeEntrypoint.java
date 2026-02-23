//? legacyforge {
/*package org.infpancakefactory.ccb.tweaks.platform.legacyforge;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.client.gui.config.ConfigScreen;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.field.command.ModCommands;
import org.infpancakefactory.ccb.tweaks.field.registry.LegacyForgeRegistry;

@Mod(CommonEntrypoint.MOD_ID)
public class LegacyForgeEntrypoint {

    public static final ConfigScreenHandler.ConfigScreenFactory FACTORY =
            new ConfigScreenHandler.ConfigScreenFactory(LegacyForgeEntrypoint::openScreen);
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