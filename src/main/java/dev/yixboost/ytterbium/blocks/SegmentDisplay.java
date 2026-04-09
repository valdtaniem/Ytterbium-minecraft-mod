package dev.yixboost.ytterbium.blocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;
import org.jspecify.annotations.Nullable;

public class SegmentDisplay extends BlockWithEntity {
    public SegmentDisplay(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(SIGNAL, 0));
    }
    public static final IntProperty SIGNAL = IntProperty.of("signal", 0, 15);

    @Override
    protected MapCodec<? extends SegmentDisplay> getCodec() {
        return createCodec(SegmentDisplay::new);
    }
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new SegmentDisplayBlockEntity(pos, state);
    }
    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
        if (!world.isClient()) {
            int signal = world.getReceivedRedstonePower(pos);
            world.setBlockState(pos, state.with(SIGNAL, signal));
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(SIGNAL);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, ModBlockEntityTypes.SEGMENT_DISPLAY, SegmentDisplayBlockEntity::tick);
    }
}
