package net.coutman.welcomekitajima.item;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.block.MiyashitaSakuraBlock;
import net.coutman.welcomekitajima.block.StardustDust;
import net.coutman.welcomekitajima.init.CreativeTabRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.List;

public class MiyashitaLocalSpecialty extends Item {
    public record LocalSpecialties(String specialtyName, Rarity rarity, boolean isBlock, Block block) {
        public Item.Settings getProperties() {
            return new Settings();
        }
    }

    public MiyashitaLocalSpecialty(Settings properties) {
        super(properties);
        ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.SMITHING_CRAFTING_ITEMS).register(content -> content.add(this));
		ItemGroupEvents.modifyEntriesEvent(CreativeTabRegistry.GENERAL_KITAJIMA_TAB).register(content -> content.add(this));
    }

    public static final List<LocalSpecialties> LOCAL_SPECIALTIES = List.of(
            new LocalSpecialties("stardust", Rarity.UNCOMMON, true, new StardustDust()),
            new LocalSpecialties("starbit", Rarity.RARE, false, null),
            new LocalSpecialties("miyashita_sakura", Rarity.UNCOMMON, true, new MiyashitaSakuraBlock())
    );

    public static void register() {
        for (LocalSpecialties entry : LOCAL_SPECIALTIES) {
            if (entry.isBlock && entry.block != null) {
                Registry.register(Registries.BLOCK, new Identifier(WelcomeKitajima.MODID, entry.specialtyName), entry.block);
            }

            Item item;
            if (entry.isBlock) {
                item = new BlockItem(entry.block, entry.getProperties());
                if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
                    BlockRenderLayerMap.INSTANCE.putBlock(entry.block, RenderLayer.getCutoutMipped());
                }
            } else {
                item = new MiyashitaLocalSpecialty(entry.getProperties());
            }
            Registry.register(Registries.ITEM, new Identifier(WelcomeKitajima.MODID, entry.specialtyName), item);
        }
    }
}
