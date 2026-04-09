package dev.yixboost.ytterbium.blocks;

import dev.yixboost.ytterbium.Ytterbium;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ClockBlockEntity extends BlockEntity {
    public ClockBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.YTTERBIUM_CLOCK, pos, state);
    }

    private int power = 0;

    public void setPower(int power){
        this.power = power;
    }

    public int getPower(){
        return this.power;
    }


    public static void tick(World world, BlockPos pos, BlockState state, ClockBlockEntity blockEntity) {
        if (world.isClient()) return;
        //if (world.isPlayerInRange(pos.getX(),pos.getY(),pos.getZ(),3)) {
        //    Ytterbium.LOGGER.info("Power is: {}", blockEntity.power);
        //}

        // if (world.getTime() % 4 == 0) ---> for every 4th tick?

        blockEntity.power = (blockEntity.power + 1) % 16;
        world.updateNeighborsAlways(pos, state.getBlock(), null);
    }
}
