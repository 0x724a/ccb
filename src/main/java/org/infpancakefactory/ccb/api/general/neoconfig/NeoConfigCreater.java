/*
package org.infpancakefactory.ccb.api.general.neoconfig;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class NeoConfigCreater {

    public Builder BUILDER = new Builder();
    public Builder cast(Object o) {
        return BUILDER.getClass().cast(o);
    }

    public ConfigValue<?> cv(Object o) {
        return (ConfigValue<?>) o;
    }

    public ModConfigSpec CONFIG;

    public NeoConfigCreater() {}

    public boolean build() {
        try { CONFIG = BUILDER.build(); return true; }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t);
        }
    }
    public Object translation(String translation) {
        try { return BUILDER.translation(translation); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public Object comment(String comment) {
        try { return BUILDER.comment(comment); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public Object push(String path) {
        try { return BUILDER.push(path); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public Object pop(Object builder) {
        try { return BUILDER.getClass().cast(builder).pop(); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public Object gameRestart(Object builder) {
        try { return BUILDER.getClass().cast(builder).gameRestart(); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public <T> Object define(String path, T value, Predicate<Object> validator) {
        try { return BUILDER.define(path, value, validator); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public <T> Object define(String path, T value) {
        try { return BUILDER.define(path, value); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public <T> Object define(String path, Supplier<T> defaultSupplier) {
        try { return BUILDER.define(path, defaultSupplier); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }
    public <T> Object define(String path, Supplier<T> defaultSupplier, Predicate<Object> validator) {
        try { return BUILDER.define(path, defaultSupplier, validator); }
        catch(Throwable t) { throw new RuntimeException("Exception in NeoConfigCreator", t); }
    }

}
*/
