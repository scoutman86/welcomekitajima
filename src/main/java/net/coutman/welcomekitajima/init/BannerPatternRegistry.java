package net.coutman.welcomekitajima.init;

import static net.coutman.welcomekitajima.WelcomeKitajima.LOGGER;

import net.minecraft.block.entity.BannerPattern;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BannerPatternRegistry {
        public static final BannerPattern PYRO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "pyro"),
                new BannerPattern("pyr")
        );
        public static final BannerPattern HYDRO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "hydro"),
                new BannerPattern("hyd")
        );
        public static final BannerPattern ANEMO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "anemo"),
                new BannerPattern("anm")
        );
        public static final BannerPattern ELECTRO_PATTERN = Registry.register(
            Registries.BANNER_PATTERN,
            new Identifier("welcomekitajima", "electro"),
            new BannerPattern("electro")
        );
        public static final BannerPattern DENDRO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "dendro"),
                new BannerPattern("den")
        );
        public static final BannerPattern CRYO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "cryo"),
                new BannerPattern("cry")
        );
        public static final BannerPattern GEO_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "geo"),
                new BannerPattern("geo")
        );
        public static final BannerPattern MIYASHITA_SAKURA_PATTERN = Registry.register(
                Registries.BANNER_PATTERN,
                new Identifier("welcomekitajima", "miyashita_sakura"),
                new BannerPattern("mys")
        );

        public static void load() {
        }
}