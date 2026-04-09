package dev.yixboost.ytterbium.blocks;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BinaryClockBlockEntity extends BlockEntity {
    public BinaryClockBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.YTTERBIUM_BINARY_CLOCK, pos, state);
    }

    private boolean power = false;

    public void setPower(boolean power){
        this.power = power;
    }

    public boolean getPower(){
        return this.power;
    }

    public static void tick(World world, BlockPos pos, BlockState state, BinaryClockBlockEntity blockEntity) {
        if (world.isClient()) return;
        blockEntity.power = !blockEntity.power;
        world.updateNeighborsAlways(pos, state.getBlock(), null);
    }
}
