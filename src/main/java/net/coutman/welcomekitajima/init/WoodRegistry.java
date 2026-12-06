package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.WoodType;
import net.minecraft.util.Identifier;

public class WoodRegistry {
    public static BlockSetType FUYUKI_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .build(new Identifier(WelcomeKitajima.MODID, "fuyuki"));
    public static WoodType FUYUKI_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK)
            .register(new Identifier(WelcomeKitajima.MODID, "fuyuki"), FUYUKI_SET_TYPE);

    public static final BlockSetType MIYASHITA_SAKURA_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.CHERRY)
            .build(new Identifier(WelcomeKitajima.MODID, "miyashita_sakura"));
    public static final WoodType MIYASHITA_SAKURA_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.CHERRY)
            .register(new Identifier(WelcomeKitajima.MODID, "miyashita_sakura"), MIYASHITA_SAKURA_SET_TYPE);

    public static final BlockSetType ASHWOOD_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .build(new Identifier(WelcomeKitajima.MODID, "ashwood"));
    public static final WoodType ASHWOOD_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK)
            .register(new Identifier(WelcomeKitajima.MODID, "ashwood"), ASHWOOD_SET_TYPE);

    public static final BlockSetType HINOKI_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .build(new Identifier(WelcomeKitajima.MODID, "hinoki"));
    public static final WoodType HINOKI_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK)
            .register(new Identifier(WelcomeKitajima.MODID, "hinoki"), HINOKI_SET_TYPE);

    public static void registerWoodTypes() {


    }
}
