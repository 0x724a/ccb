package org.infpancakefactory.ccb.tweaks.cross.registry.event;
//? legacyforge
import net.minecraftforge.eventbus.api.Event;
//? neoforge
//import net.neoforged.bus.api.Event;

//? legacyforge || neoforge {
public interface TickAction <T extends Event> {
    void action(T event);
}
//? }
