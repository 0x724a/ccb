package org.infpancakefactory.ccb.api.general.resource.resourcelocation;

import net.minecraft.resources.ResourceLocation;

public class CCBAPIResourceLocation {
    public static ResourceLocation fromNamespaceAndPath(String namespace, String path) {
        //? >= 1.21
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
        //? <1.21
        //return new ResourceLocation(namespace, path);
    }
    public static ResourceLocation parse(String path) {
        //? >= 1.21
        return ResourceLocation.parse(path);
        //? < 1.21
        //return new ResourceLocation(path);
    }
}
