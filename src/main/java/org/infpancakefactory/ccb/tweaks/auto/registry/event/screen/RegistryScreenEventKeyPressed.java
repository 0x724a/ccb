package org.infpancakefactory.ccb.tweaks.auto.registry.event.screen;

//? neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ScreenEvent;
*///? } else legacyforge {
/*import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
*///? } else fabric {
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import org.infpancakefactory.ccb.tweaks.auto.registry.event.RegistryFabricEvent;
//? }
//? legacyforge || neoforge {
/*import org.infpancakefactory.ccb.tweaks.auto.registry.event.TickAction;
*///? }
public class RegistryScreenEventKeyPressed {
    //? fabric {
    public RegistryFabricEvent<ScreenEvents.BeforeInit> screenEvents = new RegistryFabricEvent<>();
    public RegistryFabricEvent<ScreenKeyboardEvents.BeforeKeyPress> start = new RegistryFabricEvent<>();
    public RegistryFabricEvent<ScreenKeyboardEvents.AfterKeyPress> end = new RegistryFabricEvent<>();

    public static RegistryScreenEventKeyPressed create() {
        return new RegistryScreenEventKeyPressed();
    }

    public void addPre(ScreenEventKeyPressedFabric c) {
        screenEvents.add(ScreenEvents.BEFORE_INIT, (
                mc, screen, pos1, pos2
        ) -> {
            start.add(ScreenKeyboardEvents.beforeKeyPress(screen), (
                    s, p1 //? <1.21.11
                    , p2, p3
            ) -> {
                //? <1.21.11
                c.action(s, p1, p2, p3);
                //? >=1.21.11
                //c.action(s, p1.key(), p1.scancode(), p1.modifiers());
            });
            start.registry();
        });
    }
    public void addPost(ScreenEventKeyPressedFabric c) {
        screenEvents.add(ScreenEvents.BEFORE_INIT, (
                mc, screen, pos1, pos2
        ) -> {
            end.add(ScreenKeyboardEvents.afterKeyPress(screen), (
                    s, p1//? <1.21.11
                    , p2, p3
            ) -> {
                //? <1.21.11
                c.action(s, p1, p2, p3);
                //? >=1.21.11
                //c.action(s, p1.key(), p1.scancode(), p1.modifiers());
            });
            end.registry();
        });
    }

    public void registry() {
        screenEvents.registry();
    }
    //? }
    //? neoforge {
    /*public RegistryScreenEventKeyPressedNeoForge.Pre pre = new RegistryScreenEventKeyPressedNeoForge.Pre();
    public RegistryScreenEventKeyPressedNeoForge.Post post = new RegistryScreenEventKeyPressedNeoForge.Post();

    public void addPre(ScreenEventKeyPressedFabric action) {
        pre.add(action);
    }
    public void addPost(ScreenEventKeyPressedFabric action) {
        post.add(action);
    }

    *///? } else legacyforge {
    /*public RegistryScreenEventKeyPressedNeoForge.Pre pre = new RegistryScreenEventKeyPressedNeoForge.Pre();
    public RegistryScreenEventKeyPressedNeoForge.Post post = new RegistryScreenEventKeyPressedNeoForge.Post();

    public void addPre(ScreenEventKeyPressedFabric action) {
        pre.add(x -> {
            action.action(x.getScreen(), x.getKeyCode(), x.getScanCode(), x.getModifiers());
        });
    }
    public void addPost(ScreenEventKeyPressedFabric action) {
        post.add(x -> {
            action.action(x.getScreen(), x.getKeyCode(), x.getScanCode(), x.getModifiers());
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
