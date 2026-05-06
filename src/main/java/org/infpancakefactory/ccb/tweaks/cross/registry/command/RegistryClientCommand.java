package org.infpancakefactory.ccb.tweaks.cross.registry.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
//? fabric && >= 1.20 {
/*import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
*///? } else fabric {
/*import net.fabricmc.fabric.api.client.command.v1.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v1.FabricClientCommandSource;
*///? }
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
*///? } else legacyforge {
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
//? }
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.jetbrains.annotations.UnknownNullability;

import java.util.ArrayList;
import java.util.List;

public class RegistryClientCommand {

    public List<LiteralArgumentBuilder<?>> builders = new ArrayList<>();

    private RegistryClientCommand() {}

    public static RegistryClientCommand join(String id) {
        RegistryClientCommand commands = new RegistryClientCommand();
        commands.id = id;
        return commands;
    }

    String id;

    //? neoforge || (legacyforge && >=1.18) {
    @SubscribeEvent
    public void registry(RegisterClientCommandsEvent event) {
        registry(event, CommonEntrypoint.MOD_ID, builders);
    }


    public void registry(RegisterClientCommandsEvent event, String modId, @UnknownNullability List<LiteralArgumentBuilder<?>> value) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        for (LiteralArgumentBuilder<?> c: value) {
            LiteralCommandNode<CommandSourceStack> cmd = dispatcher.register(
                    createCommand(id).then((LiteralArgumentBuilder) c)
            );
        }
        LiteralCommandNode<CommandSourceStack> mainCommand = dispatcher.register(
                createCommand(id)
                        .executes((x) -> {
                            //? <1.19 {
                            Minecraft.getInstance().player.sendMessage(Component.nullToEmpty("Welcome to use CCB Tweaks!"), Util.NIL_UUID);
                            Minecraft.getInstance().player.sendMessage(Component.nullToEmpty("Let's Change Client Boom!"), Util.NIL_UUID);
                            Minecraft.getInstance().player.sendMessage(Component.nullToEmpty("Use command /ccbtweaksc clientconfig!"), Util.NIL_UUID);
                            //? } else {
                            /*x.getSource().sendSystemMessage(Component.nullToEmpty("Welcome to use CCB Tweaks!"));
                            x.getSource().sendSystemMessage(Component.nullToEmpty("Let's Change Client Boom!"));
                            x.getSource().sendSystemMessage(Component.nullToEmpty("Use command /ccbtweaksc clientconfig!"));
                            *///? }
                            return 0;
                        })
        );
    }

    public static LiteralArgumentBuilder<CommandSourceStack> createCommand(String name) {
        return Commands.literal(name);
    }
    public static RequiredArgumentBuilder createArgument(String name, ArgumentType type) {
        return Commands.argument(name, type);
    }

    //? } fabric {

    /*public void registry(String modId, List<LiteralArgumentBuilder<?>> value) {
        //? >= 1.20 {
        /^ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            for (LiteralArgumentBuilder<?> c: value) {
                dispatcher.register(
                        ClientCommandManager.literal(id).then((LiteralArgumentBuilder<FabricClientCommandSource>) c)
                );
            }
            dispatcher.register(ClientCommandManager.literal(modId + "c")
                    .executes(x -> {
                        x.getSource().sendFeedback(Component.nullToEmpty("Welcome to use CCB Tweaks!"));
                        x.getSource().sendFeedback(Component.nullToEmpty("Let's Change Client Boom!"));
                        x.getSource().sendFeedback(Component.nullToEmpty("Use command /ccbtweaksc clientconfig!"));
                        return 0;
                    })
            );
        });
        ^///? } else <1.20 {
        for (LiteralArgumentBuilder<?> c: value) {
            ClientCommandManager.DISPATCHER.register(
                    ClientCommandManager.literal(id).then((LiteralArgumentBuilder<FabricClientCommandSource>) c)
            );
        }
        ClientCommandManager.DISPATCHER.register(ClientCommandManager.literal(id)
                .executes(x -> {
                    x.getSource().sendFeedback(Component.nullToEmpty("Welcome to use CCB Tweaks!"));
                    x.getSource().sendFeedback(Component.nullToEmpty("Let's Change Client Boom!"));
                    x.getSource().sendFeedback(Component.nullToEmpty("Use command /ccbtweaksc clientconfig!"));
                    return 0;
                })
        );
        //? }

    }

    public static LiteralArgumentBuilder<FabricClientCommandSource> createCommand(String name) {
        return ClientCommandManager.literal(name);
    }
    public static RequiredArgumentBuilder createArgument(String name, ArgumentType type) {
        return ClientCommandManager.argument(name, type);
    }

    public void registryFabric() {
        registry(CommonEntrypoint.MOD_ID, builders);
    }
    *///? }

    public void add(LiteralArgumentBuilder<?> addCtx) {
        builders.add(addCtx);
    }
}
