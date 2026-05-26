package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
//? if neoforge {
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import net.neoforged.neoforge.internal.BrandingControl;
//? } legacyforge {
/*import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.internal.BrandingControl;

*///? }
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.spongepowered.asm.mixin.Mixin;
//? if neoforge || legacyforge {
@Mixin(BrandingControl.class)
public class MixinBrandingControl_ClientServerBrand {
    @WrapMethod(method = "getClientBranding")
    private static String ccbTweaks$client(Operation<String> original){
        try {
            final String a = ClientConfig.CLIENT_BRAND.get();
            if (!a.equals("neoforge"))
                return a;
        } catch (Throwable ignored) {
            return original.call();
        }
        return original.call();
    }
    @Mixin(MinecraftServer.class)
    public static class MCSMixin_ServerBrand {}
    @WrapMethod(method = "getServerBranding")
    private static String ccbTweaks$server(Operation<String> original){
        try {
            final String a = Config.SERVER_BRAND.get();
            if (!a.equals("neoforge"))
                return a;
        } catch (Throwable ignored) {
            return original.call();
        }
        return original.call();
    }
}
//? } else fabric {
/*@Mixin(ClientBrandRetriever.class)
public class MixinBrandingControl_ClientServerBrand {
    @WrapMethod(method = "getClientModName", require = 0)
    private static String ccbTweaks$a(Operation<String> original){
        try {
            return ClientConfig.CLIENT_BRAND.get();
        } catch (Throwable t) {
            return "fabric";
        }
    }
    @Mixin(MinecraftServer.class)
    public static class MCSMixin_ServerBrand {
        @WrapMethod(method = "getServerModName", require = 0)
        //? < 1.21.4
        private String ccbTweaks$a(Operation<String> original) {
        //? >= 1.21.4
        //private String ccbTweaks$a(Operation<String> original) {
            try {
                return Config.SERVER_BRAND.get();
            } catch (Throwable t) {
                return "fabric";
            }
        }
    }
}


*///? }