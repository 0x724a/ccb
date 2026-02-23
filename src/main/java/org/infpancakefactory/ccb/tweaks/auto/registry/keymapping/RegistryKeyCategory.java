package org.infpancakefactory.ccb.tweaks.auto.registry.keymapping;

//? fabric
//import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
import net.minecraft.client.KeyMapping;
import org.infpancakefactory.ccb.tweaks.client.feature.hudactions.ReleaseMouse;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationIn;

import java.util.List;

public class RegistryKeyCategory {
    public static class CategoryIn {
        String categorys;
        ResourceLocationIn categoryr;
        public static CategoryIn create(String categorys) {
            CategoryIn categoryIn = new CategoryIn();
            categoryIn
                    .categorys = categorys;
            return categoryIn;
        }
        public static CategoryIn create(ResourceLocationIn categoryr) {
            CategoryIn categoryIn = new CategoryIn();
            categoryIn.categoryr = categoryr;
            return categoryIn;
        }
        //? <1.21.11 {
        public String get() {
            return categorys;
        }
        //? } else {
        /*public KeyMapping.Category get() {
            return new KeyMapping.Category(categoryr.rl);
        }
        *///? }
    }

    public CategoryIn add(ResourceLocationIn str) {
        //? >1.21.11
        //KeyMapping.Category.register(str.rl);
        return CategoryIn.create(str);
    }

    public CategoryIn add(String str) {
        //? fabric && <1.21.11
        //KeyBindingRegistryImpl.addCategory(str);
        return CategoryIn.create(str);
    }

    public static Builder builder(String namespace) {
        return new Builder(namespace);
    }

    public static class Builder {
        public static String prefix = "key.category";
        public static String builder = "";

        public int first = 0;
        //? <1.21.11
        public String mode = "string";
        //? >=1.21.11
        //public String mode = "identifier";

        public String dot = ".";

        public String namespace;

        public Builder(String namespace) {
            this.namespace = namespace;
        }

        public Builder add(String add) {
            if (mode.equals("identifier")) {
                if (first == 0) {
                    first++;
                    builder = add;
                } else {
                    builder = builder + "." + add;
                }
            } else {
                if (first == 0) {
                    first++;
                    builder = dot + add;
                } else {
                    builder = builder + dot + add;
                }
            }
            return this;
        }

        //? <1.21.11 {
        public String build() {
            return prefix + dot + namespace + builder;
        }
        //? } else {
        /*public ResourceLocationIn build() {
            return ResourceLocationIn.create(namespace, builder);
        }
        *///? }
    }
}
