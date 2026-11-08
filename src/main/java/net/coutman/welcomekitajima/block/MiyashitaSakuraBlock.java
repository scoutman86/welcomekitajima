package net.coutman.welcomekitajima.block;

import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.coutman.welcomekitajima.item.MiyashitaLocalSpecialty;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldView;
import java.util.Collections;
import java.util.List;

public class MiyashitaSakuraBlock extends Block {
    public static final DirectionProperty FACING = FacingBlock.FACING;
    private static final VoxelShape SHAPE_UP = Block.createCuboidShape(4, 0,4, 12, 2, 12);
    private static final VoxelShape SHAPE_DOWN = Block.createCuboidShape(4, 14,4, 12, 16, 12);
    private static final VoxelShape SHAPE_WEST = Block.createCuboidShape(14, 4, 4, 16, 12, 12);
    private static final VoxelShape SHAPE_EAST = Block.createCuboidShape(0, 4, 4, 2, 12, 12);
    private static final VoxelShape SHAPE_NORTH = Block.createCuboidShape(4, 4, 14, 12, 12, 16);
    private static final VoxelShape SHAPE_SOUTH = Block.createCuboidShape(4, 4, 0, 12, 12, 2);
    public static AbstractBlock.Settings PROPERTIES = AbstractBlock.Settings.create()
            .burnable()
            .sounds(BlockSoundGroup.GRASS);

    public MiyashitaSakuraBlock() {
        super(PROPERTIES);
        this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.DOWN));
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> content.add(this));

    }
    @Override
    public VoxelShape getOutlineShape(BlockState blockState, BlockView blockGetter, BlockPos blockPos, ShapeContext collisionContext) {
        return switch (blockState.get(FACING)) {
            case UP -> SHAPE_UP;
            case DOWN -> SHAPE_DOWN;
            case WEST -> SHAPE_WEST;
            case EAST -> SHAPE_EAST;
            case NORTH -> SHAPE_NORTH;
            case SOUTH -> SHAPE_SOUTH;
            default -> SHAPE_UP;
        };
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return this.getDefaultState().with(FACING, context.getSide());
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean canPlaceAt(BlockState state, WorldView level, BlockPos pos) {
        Direction facing = state.contains(Properties.FACING)
                ? state.get(Properties.FACING)
                : Direction.DOWN;

        BlockPos supportPos = pos.offset(facing.getOpposite());

        BlockState supportState = level.getBlockState(supportPos);
        return !supportState.isAir() && !supportState.isOf(this);
    }

    @Override
    public List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
        List<ItemStack> dropsOriginal = super.getDroppedStacks(state, builder);
        if (!dropsOriginal.isEmpty())
            return dropsOriginal;
        return Collections.singletonList(new ItemStack(this, 1));
    }
}
