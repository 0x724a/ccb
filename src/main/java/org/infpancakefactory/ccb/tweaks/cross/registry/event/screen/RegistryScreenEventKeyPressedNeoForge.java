package org.infpancakefactory.ccb.tweaks.cross.registry.event.screen;

//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
*///? } else legacyforge {
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
//? }

//? legacyforge || neoforge
import org.infpancakefactory.ccb.tweaks.cross.registry.event.TickAction;

import java.util.ArrayList;
import java.util.List;

public class RegistryScreenEventKeyPressedNeoForge {
    //? neoforge {
    /*public static class Post {
        List<TickAction<ScreenEvent.KeyPressed.Post>> actions = new ArrayList<>();

        public void add(ScreenEventKeyPressedFabric a) {
            this.actions.add(x -> {
                a.action(x.getScreen(), x.getKeyCode(), x.getScanCode(), x.getModifiers());
            });
        }

        @SubscribeEvent
        public void event(ScreenEvent.KeyPressed.Post event) {
            for (var a : this.actions) {
                a.action(event);
            }

        }
    }
    public static class Pre {
        List<TickAction<ScreenEvent.KeyPressed.Pre>> actions = new ArrayList<>();

        public void add(ScreenEventKeyPressedFabric a) {
            this.actions.add(x -> {
                a.action(x.getScreen(), x.getKeyCode(), x.getScanCode(), x.getModifiers());
            });
        }

        @SubscribeEvent
        public void event (ScreenEvent.KeyPressed.Pre event) {
            for (var a : this.actions) {
                a.action(event);
            }
        }
    }
    *///? } else legacyforge && >=1.19 {
    /*public static class Post {
        List<TickAction<ScreenEvent.KeyPressed.KeyPressed.Post>> actions = new ArrayList<>();

        public void add(TickAction<ScreenEvent.KeyPressed.Post> a) {
            this.actions.add(a);
        }

        @SubscribeEvent
        public void event(ScreenEvent.KeyPressed.Post event) {
            for (var a : this.actions) {
                a.action(event);
            }

        }
    }
    public static class Pre {
        List<TickAction<ScreenEvent.KeyPressed.Pre>> actions = new ArrayList<>();

        public void add (TickAction<ScreenEvent.KeyPressed.Pre> a) {
            this.actions.add(a);
        }
        @SubscribeEvent
        public void event (ScreenEvent.KeyPressed.Pre event) {
            for (var a : this.actions) {
               a.action(event);
            }
        }
    }*/
    //? } else !fabric {
    public static class Post {
        List<TickAction<ScreenEvent.KeyboardKeyPressedEvent.Post>> actions = new ArrayList<>();

        public void add(TickAction<ScreenEvent.KeyboardKeyPressedEvent.Post> a) {
            this.actions.add(a);
        }

        @SubscribeEvent
        public void event(ScreenEvent.KeyboardKeyPressedEvent.Post event) {
            for (var a : this.actions) {
                a.action(event);
            }

        }
    }
    public static class Pre {
        List<TickAction<ScreenEvent.KeyboardKeyPressedEvent.Pre>> actions = new ArrayList<>();

        public void add (TickAction<ScreenEvent.KeyboardKeyPressedEvent.Pre> a) {
            this.actions.add(a);
        }
        @SubscribeEvent
        public void event (ScreenEvent.KeyboardKeyPressedEvent.Pre event) {
            for (var a : this.actions) {
                a.action(event);
            }
        }
    }
    //? }
}
