package org.infpancakefactory.ccb.tweaks.fabric;

//? fabric {
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.neoforged.fml.config.ModConfig;
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;
import org.infpancakefactory.ccb.tweaks.clientonly.PressButtonEvent;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.ConfigScreen;
import org.infpancakefactory.ccb.tweaks.squareful.helper.SquarefulHelperScreen;
import org.infpancakefactory.ccb.tweaks.squareful.helper.SquarefulHelperScreenOpen;

import static org.infpancakefactory.ccb.tweaks.MainEntrypoint.MOD_ID;

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        NeoForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MOD_ID + "-client.toml");
        NeoForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MOD_ID + "-common.toml");
        MainEntrypoint.LOG.info("Initializing {} Client", MOD_ID);
        PressButtonEvent.releaseMouseEventRegistry();
        SquarefulHelperScreenOpen.actionRegistry();
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
                dispatcher.register(ClientCommandManager.literal("ccbtweaksclient")
                    .executes((context) -> {
                        /*context.getSource().sendFeedback(Component.literal("此命令是客户端执行的！"));*/
                        Minecraft client = context.getSource().getClient();
                        //? <1.21.2
                        //client.tell(() -> {
                        //? >=1.21.2
                        client.schedule(() -> {
                            client.setScreen(new ConfigScreen(context.getSource().getClient().screen));
                        });
                        return 1;
                    })
                );
        });
    }
}
//?}