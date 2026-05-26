package org.infpancakefactory.ccb.tweaks.cross.united.neoforge;

//? neoforge || (fabric && >=1.20.2)
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;
//? legacyforge || (fabric && <1.20.2)
//import net.minecraftforge.common.ForgeConfigSpec.IntValue;

public class IntValueIn {
    IntValue intValue;

    private IntValueIn(IntValue spec) {
        this.intValue = spec;
    }

    public static IntValueIn of(IntValue spec) {
        return new IntValueIn(spec);
    }

    public IntValue get() {
        return intValue;
    }
}
