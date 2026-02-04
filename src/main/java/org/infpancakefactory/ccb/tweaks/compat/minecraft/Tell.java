package org.infpancakefactory.ccb.tweaks.compat.minecraft;

import net.minecraft.util.thread.BlockableEventLoop;

public class Tell {
    public static void tell(BlockableEventLoop mc, Runnable task) {
        //? <1.21.2
        //mc.tell(task);
        //? >=1.21.2
        mc.schedule(task);
    }
}
