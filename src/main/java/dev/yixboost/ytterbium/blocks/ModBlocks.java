package dev.yixboost.ytterbium.blocks;

import dev.yixboost.ytterbium.Ytterbium;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {
    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));


        RegistryKey<Item> itemKey = keyOfItem(name);
        BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
        Registry.register(Registries.ITEM, itemKey, blockItem);


        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Ytterbium.MOD_ID, name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Ytterbium.MOD_ID, name));
    }

    public static final Block YTTERBIUM_ORE = register(
            "ytterbium_ore",
            Block::new,
            AbstractBlock.Settings.create().sounds(BlockSoundGroup.STONE).strength(3.0f)
    );


    public static final Block YTTERBIUM_CLOCK = register(
            "ytterbium_clock",
            YtterbiumClock::new,
            AbstractBlock.Settings.create().sounds(BlockSoundGroup.COPPER_BULB).strength(1.0f)
    );

    public static final Block YTTERBIUM_BINARY_CLOCK = register(
            "ytterbium_binary_clock",
            YtterbiumBinaryClock::new,
            AbstractBlock.Settings.create().sounds(BlockSoundGroup.COPPER_GRATE).strength(1.0f)
    );

    public static final Block SEGMENT_DISPLAY = register(
            "segment_display",
            SegmentDisplay::new,
            AbstractBlock.Settings.create().sounds(BlockSoundGroup.TRIAL_SPAWNER).strength(1.0f)
    );


    public static void initialise() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register((itemGroup) -> {
            itemGroup.add(ModBlocks.YTTERBIUM_ORE.asItem());
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register((itemGroup) -> {
            itemGroup.add(ModBlocks.YTTERBIUM_CLOCK.asItem());
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register((itemGroup) -> {
            itemGroup.add(ModBlocks.YTTERBIUM_BINARY_CLOCK.asItem());
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register((itemGroup) -> {
            itemGroup.add(ModBlocks.SEGMENT_DISPLAY.asItem());
        });
    }
}