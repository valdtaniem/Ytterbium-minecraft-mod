package dev.yixboost.ytterbium;

import dev.yixboost.ytterbium.blocks.ModBlockEntityTypes;
import dev.yixboost.ytterbium.blocks.ModBlocks;
import dev.yixboost.ytterbium.items.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.entity.ItemEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Ytterbium implements ModInitializer {
    public static final String MOD_ID = "ytterbium";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Ytterbium initializing");
        ModItems.initialize();
        ModBlocks.initialise();
        ModWorldGen.initialise();
        ModEffects.registerEffects();
        ModBlockEntityTypes.initialize();

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof ItemEntity itemEntity) {
                if (itemEntity.getStack().isOf(ModItems.YTTERBIUM_POWDER)) {
                    itemEntity.setOnFireFor(100);
                }
            }
        });

        LOGGER.info("Ytterbium initialised");
    }
}