package com.origincraft.whitestone;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WhiteStone implements ModInitializer {
    public static final String MOD_ID = "whitestone";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("White Stone mod initialized.");
        // Next step: register the White Stone item and its permanent effects.
    }
}
