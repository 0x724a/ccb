package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

//? >=1.21.11
//import net.minecraft.resources.Identifier;
//? <1.21.11
import net.minecraft.resources.ResourceLocation;

public class ResourceLocationIn {
    //? <1.21.11
    public ResourceLocation
    //? >=1.21.11
    //public Identifier
            rl;

    public ResourceLocationIn(String n, String p) {
        rl = ResourceLocationParse.fromNamespaceAndPath(n, p);
    }

    public static ResourceLocationIn create(String n, String p) {
        return new ResourceLocationIn(n, p);
    }

}
