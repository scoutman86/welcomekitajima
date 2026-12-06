package net.coutman.welcomekitajima.init;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.minecraft.block.sapling.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import org.jetbrains.annotations.Nullable;

public class TreeRegistry {
    public static final RegistryKey<ConfiguredFeature<?, ?>> FUYUKI_TREE = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE,
            new Identifier(WelcomeKitajima.MODID, "fuyuki")
    );
    public static final RegistryKey<ConfiguredFeature<?, ?>> MIYASHITA_SAKURA_TREE = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE,
            new Identifier(WelcomeKitajima.MODID, "miyashita_sakura")
    );
    public static final RegistryKey<ConfiguredFeature<?, ?>> ASHWOOD_TREE = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE,
            new Identifier(WelcomeKitajima.MODID, "ashwood")
    );
    public static final RegistryKey<ConfiguredFeature<?, ?>> HINOKI_TREE = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE,
            new Identifier(WelcomeKitajima.MODID, "hinoki")
    );


    public static class FuyukiGrower extends SaplingGenerator {
        @Nullable
        @Override
        protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean hasFlowers) {
            return FUYUKI_TREE;
        }
    }
    public static class MiyashitaSakuraGrower extends SaplingGenerator {
        @Nullable
        @Override
        protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean hasFlowers) {
            return MIYASHITA_SAKURA_TREE;
        }
    }
    public static class AshwoodTreeGrower extends SaplingGenerator {
        @Nullable
        @Override
        protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean hasFlowers) {
            return ASHWOOD_TREE;
        }
    }
    public static class HinokiTreeGrower extends SaplingGenerator {
        @Nullable
        @Override
        protected RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(Random random, boolean hasFlowers) {
            return HINOKI_TREE;
        }
    }
}
