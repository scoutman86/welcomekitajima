package net.coutman.welcomekitajima.block.miyashita_sakura;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.coutman.welcomekitajima.init.WoodRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.AbstractBlock.Settings;
import net.minecraft.block.Block;
import net.minecraft.block.SignBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.enums.Instrument;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SignItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class MiyashitaSakuraSignBlock {
    private static final String WOOD = "miyashita_sakura";

    public static Settings PROPERTIES = Settings.create()
            .instrument(Instrument.BASS)
            .sounds(BlockSoundGroup.WOOD)
            .strength(1.0f)
            .noCollision();

    public static Block MIYASHITA_SAKURA_SIGN = new SignBlock(PROPERTIES, WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);
    public static Block MIYASHITA_SAKURA_WALL_SIGN = new WallSignBlock(PROPERTIES, WoodRegistry.MIYASHITA_SAKURA_WOOD_TYPE);

    public static BlockEntityType<SignBlockEntity> MIYASHITA_SAKURA_SIGN_BLOCK_ENTITY = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            new Identifier(WelcomeKitajima.MODID, "miyashita_sakura_sign_entity"),
            FabricBlockEntityTypeBuilder.create(SignBlockEntity::new, MIYASHITA_SAKURA_SIGN, MIYASHITA_SAKURA_WALL_SIGN).build(null)
    );

    private static void registerSign(String woodName, Block standingSign, Block wallSign) {
        Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_sign"), standingSign);
        Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, woodName + "_wall_sign"), wallSign);

        Item item = Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, woodName + "_sign"),
                new SignItem(new Item.Settings().maxCount(16), standingSign, wallSign));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> content.add(item));
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(item));
    }

    public static void register() {
        registerSign(WOOD, MIYASHITA_SAKURA_SIGN, MIYASHITA_SAKURA_WALL_SIGN);
    }
}
