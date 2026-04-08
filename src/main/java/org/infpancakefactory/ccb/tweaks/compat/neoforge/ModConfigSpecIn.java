package org.infpancakefactory.ccb.tweaks.compat.neoforge;

//? neoforge || (fabric && >=1.20.2)
//import net.neoforged.neoforge.common.ModConfigSpec;
//? legacyforge || (fabric && <1.20.2)
import net.minecraftforge.common.ForgeConfigSpec;


public class ModConfigSpecIn {
    //? neoforge || (fabric && >=1.20.2)
    //ModConfigSpec spec;
    //? legacyforge || (fabric && <1.20.2)
    ForgeConfigSpec spec;

    //? neoforge || (fabric && >=1.20.2) {
    /*private ModConfigSpecIn(ModConfigSpec spec) {
        this.spec = spec;
    }

    public static ModConfigSpecIn of(ForgeConfigSpec spec) {
        return new ModConfigSpecIn(spec);
    }

    public ForgeConfigSpec get() {
        return spec;
    }
    *///? } else {
    private ModConfigSpecIn(ModConfigSpec spec) {
        this.spec = spec;
    }

    public static ModConfigSpecIn of(ForgeConfigSpec spec) {
        return new ModConfigSpecIn(spec);
    }

    public ForgeConfigSpec get() {
        return spec;
    }

    //? }
}
