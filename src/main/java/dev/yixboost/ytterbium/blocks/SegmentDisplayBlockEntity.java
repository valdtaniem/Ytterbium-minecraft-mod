package dev.yixboost.ytterbium.blocks;

import dev.yixboost.ytterbium.Ytterbium;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SegmentDisplayBlockEntity extends BlockEntity {
    public SegmentDisplayBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.SEGMENT_DISPLAY, pos, state);
    }

    private int signal = 0;


    public void onRedstoneUpdate(int signal){
        this.signal = signal;
        markDirty();
    }

    public static void tick(World world, BlockPos pos, BlockState state, SegmentDisplayBlockEntity blockEntity) {
        if (world.isClient()) return;
        //if (world.isPlayerInRange(pos.getX(),pos.getY(),pos.getZ(),2)) {
        //    Ytterbium.LOGGER.info("Segment Power is: {}", blockEntity.signal);
        //}
        //blockEntity.power = (blockEntity.power + 1) % 16; update with input power


        world.updateNeighborsAlways(pos, state.getBlock(), null);
    }
}
