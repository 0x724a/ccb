package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.internal.BrandingControl;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BrandingControl.class)
public class MixinBrandingControl_ClientServerBrand {
    @WrapMethod(method = "getClientBranding")
    private static String client(Operation<String> original){
        try {
            final String a = ClientConfig.CLIENT_BRAND.get();
            if (!a.equals("neoforge"))
                return a;
        } catch (Throwable ignored) {
            return original.call();
        }
        return original.call();
    }

    @WrapMethod(method = "getServerBranding")
    private static String server(Operation<String> original){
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
