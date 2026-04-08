package org.infpancakefactory.ccb.tweaks.auto.registry.event.tick;
//? fabric {
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.Event;
import org.infpancakefactory.ccb.tweaks.auto.registry.event.RegistryFabricEvent;
//? }
//? neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.infpancakefactory.ccb.tweaks.auto.registry.event.TickAction;
*///? } else legacyforge {
/*import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.infpancakefactory.ccb.tweaks.auto.registry.event.TickAction;
*///? }

public class RegistryClientTickEvent {
    //? fabric {
    public RegistryFabricEvent<ClientTickEvents.StartTick> start = new RegistryFabricEvent<>();
    public RegistryFabricEvent<ClientTickEvents.EndTick> end = new RegistryFabricEvent<>();

    public static RegistryClientTickEvent create() {
        return new RegistryClientTickEvent();
    }

    public void addPre(ClientTickEvents.StartTick c) {
        start.add(ClientTickEvents.START_CLIENT_TICK, c);
    }
    public void addPost(ClientTickEvents.EndTick c) {
        end.add(ClientTickEvents.END_CLIENT_TICK, c);
    }

    public void registry() {
        start.registry();
        end.registry();
    }
    //? }
    //? neoforge {
    /*public RegistryClientTickEventNeoForge.Pre pre = new RegistryClientTickEventNeoForge.Pre();
    public RegistryClientTickEventNeoForge.Post post = new RegistryClientTickEventNeoForge.Post();

    public void addPre(TickAction<ClientTickEvent.Pre> action) {
        pre.add(x -> {
             action.action(x);
        });
    }
    public void addPost(TickAction<ClientTickEvent.Post> action) {
        post.add(x -> {
             action.action(x);
        });
    }
    
    *///? } else legacyforge {
    /*public RegistryClientTickEventNeoForge.Pre pre = new RegistryClientTickEventNeoForge.Pre();
    public RegistryClientTickEventNeoForge.Post post = new RegistryClientTickEventNeoForge.Post();

    public void addPre(TickAction<TickEvent.ClientTickEvent> action) {
        pre.add(x -> {
            if (x.phase == TickEvent.Phase.START)
                action.action(x);
        });
    }
    public void addPost(TickAction<TickEvent.ClientTickEvent> action) {
        post.add(x -> {
            if (x.phase == TickEvent.Phase.END)
                action.action(x);
        });
    }
    *///? }

    //? legacyforge || neoforge {
    /*public void registry(IEventBus bus) {
        bus.register(pre);
        bus.register(post);
    }
    *///? }


}
