package dev.yixboost.ytterbium.blocks;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntityTypes {
    public static <T extends BlockEntityType<?>> T register(String path, T blockEntityType) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("ytterbium", path), blockEntityType);
    }

    public static final BlockEntityType<ClockBlockEntity> YTTERBIUM_CLOCK = register(
            "ytterbium_clock",
            FabricBlockEntityTypeBuilder.create(ClockBlockEntity::new, ModBlocks.YTTERBIUM_CLOCK).build()
    );

    public static final BlockEntityType<BinaryClockBlockEntity> YTTERBIUM_BINARY_CLOCK = register(
            "ytterbium_binary_clock",
            FabricBlockEntityTypeBuilder.create(BinaryClockBlockEntity::new, ModBlocks.YTTERBIUM_BINARY_CLOCK).build()
    );

    public static final BlockEntityType<SegmentDisplayBlockEntity> SEGMENT_DISPLAY = register(
            "segment_display",
            FabricBlockEntityTypeBuilder.create(SegmentDisplayBlockEntity::new, ModBlocks.SEGMENT_DISPLAY).build()
    );

    public static void initialize() {
    }
}
