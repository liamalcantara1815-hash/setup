package com.tecladosratones;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TecladosRatones implements ModInitializer {
    public static final String MOD_ID = "teclados_ratones";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Los bloques primero: sus ítems se registran junto a ellos y la pestaña creativa los usa.
        ModBlocks.init();
        ModItems.init();
        LOGGER.info("Teclados y Ratones cargado. ¡A teclear!");
    }
}
