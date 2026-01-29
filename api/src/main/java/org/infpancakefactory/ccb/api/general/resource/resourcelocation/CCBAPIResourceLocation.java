package org.infpancakefactory.ccb.api.general.resource.resourcelocation;

//? <1.21.11
import net.minecraft.resources.ResourceLocation;
//? >=1.21.11
//import net.minecraft.resources.Identifier;

public class CCBAPIResourceLocation {
    //? <1.21.11
    public static ResourceLocation fromNamespaceAndPath(String namespace, String path) {
    //? >=1.21.11
    //public static Identifier fromNamespaceAndPath(String namespace, String path) {
        //? >= 1.21 && < 1.21.11
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
        //? <1.21
        //return new ResourceLocation(namespace, path);
        //? >=1.21.11
        //return Identifier.fromNamespaceAndPath(namespace, path);
    }
    //? <1.21.11
    public static ResourceLocation parse(String path) {
    //? >= 1.21.11
    //public static Identifier parse(String path) {
        //? >= 1.21 && < 1.21.11
        return ResourceLocation.parse(path);
        //? < 1.21
        //return new ResourceLocation(path);
        //? >=1.21.11
        //return Identifier.parse(path);
    }
}
