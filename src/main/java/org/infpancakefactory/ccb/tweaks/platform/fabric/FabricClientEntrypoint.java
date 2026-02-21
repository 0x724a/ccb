package org.infpancakefactory.ccb.tweaks.platform.fabric;
//? >=1.20 && fabric {

/*import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.network.chat.Component;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;*///? }
//? if fabric {
/*import net.minecraft.client.Minecraft;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.auto.registry.command.RegistryClientCommand;
import org.infpancakefactory.ccb.tweaks.client.feature.hudactions.ReleaseMouseEvent;
import org.infpancakefactory.ccb.tweaks.client.gui.config.ConfigScreen;
import org.infpancakefactory.ccb.tweaks.client.feature.squareful.helper.SquarefulHelperScreenOpen;

import static org.infpancakefactory.ccb.tweaks.CommonEntrypoint.MOD_ID;
import net.fabricmc.api.ClientModInitializer;
import org.infpancakefactory.ccb.tweaks.field.command.ModCommands;

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CommonEntrypoint.LOG.info("Initializing {} Client", MOD_ID);
        CommonEntrypoint.clientInit();
        ReleaseMouseEvent.releaseMouseEventRegistry();
        SquarefulHelperScreenOpen.actionRegistry();
        ModCommands.clientRegister.registryFabric();
        *///? }

        //? fabric && >= 1.20 {
        /*ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
                dispatcher.register(ClientCommandManager.literal("ccbtweaksclient")
                    .executes((context) -> {
                        context.getSource().sendFeedback(Component.literal("此命令是客户端执行的！"));
                        Minecraft client = context.getSource().getClient();
                        //? <1.21.2
                        client.tell(() -> {
                        //? >=1.21.2
                        //client.schedule(() -> {
                            client.setScreen(new ConfigScreen(context.getSource().getClient().screen));
                        });
                        return 1;
                    })
                );
        });
        *///? }
        //? fabric {
    /*}
}
*///? }