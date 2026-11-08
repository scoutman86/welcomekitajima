package net.coutman.welcomekitajima.block;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.*;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.Instrument;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import java.util.LinkedHashMap;
import java.util.Map;

public class TrafficLamps extends Block {
    public static final BooleanProperty LIT = Properties.LIT;
    public static final Map<DyeColor, Block> TRAFFIC_LAMPS = new LinkedHashMap<>();

    public TrafficLamps(Settings properties) {
        super(properties);
        this.setDefaultState(this.getDefaultState().with(LIT, false));
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext context) {
        return this.getDefaultState().with(LIT, context.getWorld().isReceivingRedstonePower(context.getBlockPos()));
    }

    @Override
    public void neighborUpdate(BlockState state, World level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean moved) {
        if (!level.isClient) {
            boolean isPowered = level.isReceivingRedstonePower(pos);
            if (isPowered != state.get(LIT)) {
                if (isPowered) {
                    level.setBlockState(pos, state.with(LIT, true), 3);
                } else {
                    level.scheduleBlockTick(pos, this, 4);
                }
            }
        }
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld level, BlockPos pos, Random random) {
        if (state.get(LIT) && !level.isReceivingRedstonePower(pos)) {
            level.setBlockState(pos, state.with(LIT, false), 3);
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    public static AbstractBlock.Settings PROPERTIES = AbstractBlock.Settings.create()
            .luminance((state) -> state.get(TrafficLamps.LIT) ? 15 : 0)
            .instrument(Instrument.PLING)
            .sounds(BlockSoundGroup.GLASS)
            .mapColor(MapColor.IRON_GRAY)
            .strength(1.8f, 10f);

    private static final DyeColor[] MODERN_COLOR_ORDER = new DyeColor[]{
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK
    };

    public static void registerBlocks() {
        for (DyeColor color : MODERN_COLOR_ORDER) {
            String name = color.getName() + "_traffic_lamp";
            Block block = new TrafficLamps(PROPERTIES);

            register(name, block);
            TRAFFIC_LAMPS.put(color, block);
        }
    }

    private static void register(String registryName, Block call) {
        Block block = Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, registryName), call);
        Item item = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, registryName), new BlockItem(block, new Item.Settings()));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COLORED_BLOCKS).register(content -> content.add(item));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(item));
    }

    public static void clientInit() {
        TRAFFIC_LAMPS.values().forEach(block ->
                BlockRenderLayerMap.INSTANCE.putBlock(block, RenderLayer.getSolid())
        );
    }
}

