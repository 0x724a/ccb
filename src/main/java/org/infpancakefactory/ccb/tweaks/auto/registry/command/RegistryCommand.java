package org.infpancakefactory.ccb.tweaks.auto.registry.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
*///? } else legacyforge {
/*import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
*///? }
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.auto.registry.impl.AbstractRegistry;

import java.util.ArrayList;
import java.util.List;

public class RegistryCommand {

    public List<LiteralArgumentBuilder<CommandSourceStack>> builders = new ArrayList<>();

    //? neoforge || legacyforge {
    /*@SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        registry(event, CommonEntrypoint.MOD_ID, builders);
    }

    public void registry(ServerStartingEvent event, String modId, List<LiteralArgumentBuilder<CommandSourceStack>> value) {
        for (LiteralArgumentBuilder<CommandSourceStack> c: value) {
            CommandDispatcher<CommandSourceStack> dispatcher = event.getServer().getCommands().getDispatcher();//getDispatcher();
            LiteralCommandNode<CommandSourceStack> cmd = dispatcher.register(
                    Commands.literal(modId).then(c)
            );
        }
    }

    *///? }

    public void add(LiteralArgumentBuilder<CommandSourceStack> addCtx) {
        builders.add(addCtx);
    }
}
