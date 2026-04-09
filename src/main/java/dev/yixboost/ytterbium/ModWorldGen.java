package dev.yixboost.ytterbium;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public final class ModWorldGen {

    public static final RegistryKey<PlacedFeature> YTTERBIUM_ORE_PLACED_KEY =
            RegistryKey.of(
                    RegistryKeys.PLACED_FEATURE,
                    Identifier.of(Ytterbium.MOD_ID, "ore_custom")
            );

    public static void initialise() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                YTTERBIUM_ORE_PLACED_KEY
        );
    }

    private ModWorldGen() {}
}