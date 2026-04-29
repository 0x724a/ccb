package org.infpancakefactory.ccb.tweaks.cross.registry.event;
//? fabric {
/*import com.llamalad7.mixinextras.lib.apache.commons.tuple.Pair;
import net.fabricmc.fabric.api.event.Event;


import java.util.ArrayList;
import java.util.List;

public class RegistryFabricEvent <T> {
    public static <T> RegistryFabricEvent<T> create(T event) {
        return new RegistryFabricEvent<T>();
    }

    List<Pair<Event<T>, T>> events = new ArrayList<>();

    public void add(Event<T> event, T value) {
        events.add(Pair.of(event, value));
    }

    public void registry() {
        events.forEach(pair -> {
            pair.getLeft().register(pair.getRight());
        });
    }
}
*///? }