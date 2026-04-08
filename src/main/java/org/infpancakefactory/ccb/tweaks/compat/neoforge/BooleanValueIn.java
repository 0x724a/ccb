package org.infpancakefactory.ccb.tweaks.compat.neoforge;

//? neoforge || (fabric && >=1.20.2)
//import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
//? legacyforge || (fabric && <1.20.2)
import net.minecraftforge.common.ForgeConfigSpec.BooleanValue;

public class BooleanValueIn {
    BooleanValue spec;

    private BooleanValueIn(BooleanValue spec) {
        this.spec = spec;
    }

    public static BooleanValueIn of(BooleanValue spec) {
        return new BooleanValueIn(spec);
    }

    public BooleanValue get() {
        return spec;
    }
}
