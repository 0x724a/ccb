package org.infpancakefactory.ccb.tweaks.cross.registry.impl;

import java.util.List;

public abstract class AbstractRegistry <T, V> {
    public AbstractRegistry() {}

    public abstract void registry(T event, String modId, List<V> value);

    public void add(V addCtx) {

    }
}
