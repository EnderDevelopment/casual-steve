package com.enderdevelopment.steveoutfit;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SteveOutfitMod implements ModInitializer {
    public static final String MOD_ID = "steve_outfit";
    public static final Logger LOGGER = LoggerFactory.getLogger("Steve Outfit");

    @Override
    public void onInitialize() {
        LOGGER.info("Steve Outfit skin texture included: steve_outfit:textures/steve_outfit.png");
    }
}
