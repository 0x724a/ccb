package org.infpancakefactory.ccb.tweaks.field.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.client.Minecraft;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.auto.registry.command.RegistryClientCommand;
import org.infpancakefactory.ccb.tweaks.client.gui.config.ConfigScreen;
import org.infpancakefactory.ccb.tweaks.client.gui.config.ConfigScreenCreator;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.SimpleScreen;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.Tell;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;

public class ModCommands {
    public static RegistryClientCommand clientRegister;
    static {
        clientRegister = new RegistryClientCommand();
        clientRegister.add(RegistryClientCommand.createCommand("clientconfig")
                .executes((context) -> {
                    Minecraft mc = Minecraft.getInstance();
                    Tell.tell(mc, () -> {
                        mc.setScreen(new ConfigScreen(mc.screen));
                    });
                    return 0;
                })
        );
        clientRegister.add(RegistryClientCommand.createCommand("set_brand")
                .executes((context) -> {
                    return 0;
                })
                .then(
                        RegistryClientCommand.createArgument("client_brand", StringArgumentType.string())
                            .executes(x -> {
                                ClientConfig.CLIENT_BRAND.set(StringArgumentType.getString(x, "client_brand"));
                                CommonEntrypoint.LOG.info("Brand (Client) change to " + StringArgumentType.getString(x, "client_brand"));
                                return 1;
                            })
                )
        );
        clientRegister.add(RegistryClientCommand.createCommand("newcommandscreen")
                .executes((context) -> {
                    var mc = Minecraft.getInstance();
                    Tell.tell(mc, () -> {
                        mc.setScreen(ConfigScreenCreator.open());
                    });
                    return 0;
                })
        );
    }
}
