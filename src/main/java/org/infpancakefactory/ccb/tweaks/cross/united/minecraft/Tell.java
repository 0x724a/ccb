package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.util.thread.BlockableEventLoop;
import org.infpancakefactory.ccb.tweaks.Platform;

public class Tell {
    public static void tell(BlockableEventLoop mc, Runnable task) {
        //? <1.21.2
        mc.tell(task);
        //? >=1.21.2
        //mc.schedule(task);
    }
    public static void te(Runnable task) {
        if (!Platform.INSTANCE.isClientSide()) return;
        Minecraft mc = Minecraft.getInstance();
        //? <1.21.2
        mc.tell(task);
        //? >=1.21.2
        //mc.schedule(task);
    }
}
