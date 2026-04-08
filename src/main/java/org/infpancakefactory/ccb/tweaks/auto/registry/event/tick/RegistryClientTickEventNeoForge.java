package org.infpancakefactory.ccb.tweaks.auto.registry.event.tick;

//? neoforge {
/*import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
*///? } else legacyforge {
/*import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
*///? }
//? legacyforge || neoforge {
/*import org.infpancakefactory.ccb.tweaks.auto.registry.event.TickAction;
*///? }
import java.util.ArrayList;
import java.util.List;

public class RegistryClientTickEventNeoForge {
    //? neoforge {
    /*public static class Post {
        List<TickAction<ClientTickEvent.Post>> actions = new ArrayList<>();

        public void add(TickAction<ClientTickEvent.Post> a) {
            this.actions.add(a);
        }

        @SubscribeEvent
        public void event(ClientTickEvent.Post event) {
            for (var a : this.actions) {
                a.action(event);
            }

        }
    }
    public static class Pre {
        List<TickAction<ClientTickEvent.Pre>> actions = new ArrayList<>();

        public void add (TickAction <ClientTickEvent.Pre > a) {
            this.actions.add(a);
        }
        @SubscribeEvent
        public void event (ClientTickEvent.Pre event) {
            for (var a : this.actions) {
               a.action(event);
            }
        }
    }
    *///? } else legacyforge {
    /*public static class Post {
        List<TickAction<TickEvent.ClientTickEvent>> actions = new ArrayList<>();

        public void add(TickAction<TickEvent.ClientTickEvent> a) {
            this.actions.add(a);
        }

        @SubscribeEvent
        public void event(TickEvent.ClientTickEvent event) {
            for (var a : this.actions) {
                a.action(event);
            }

        }
    }
    public static class Pre {
        List<TickAction<TickEvent.ClientTickEvent>> actions = new ArrayList<>();

        public void add (TickAction<TickEvent.ClientTickEvent> a) {
            this.actions.add(a);
        }
        @SubscribeEvent
        public void event (TickEvent.ClientTickEvent event) {
            for (var a : this.actions) {
               a.action(event);
            }
        }
    }
    *///? }
}
