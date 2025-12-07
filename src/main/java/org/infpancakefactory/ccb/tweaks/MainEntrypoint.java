package org.infpancakefactory.ccb.tweaks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainEntrypoint {

    public static final String MOD_ID = "ccbtweaks";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOG.info("Initializing {} on Loader", MOD_ID);//, Platform.INSTANCE.loader());
    }

}
