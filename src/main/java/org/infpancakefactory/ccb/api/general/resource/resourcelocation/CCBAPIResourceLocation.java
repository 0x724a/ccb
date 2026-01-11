package org.infpancakefactory.ccb.api.general.resource.resourcelocation;

public class CCBAPIResourceLocation {
    public static net.minecraft.resources.ResourceLocation fromNamespaceAndPath(String namespace, String path) {
        return net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(namespace, path);
    }
    public static net.minecraft.resources.ResourceLocation parse(String path) {
        return net.minecraft.resources.ResourceLocation.parse(path);
    }
}
