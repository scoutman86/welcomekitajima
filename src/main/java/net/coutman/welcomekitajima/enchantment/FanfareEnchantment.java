package net.coutman.welcomekitajima.enchantment;

import net.coutman.welcomekitajima.item.CatalystWeapon;
import net.coutman.welcomekitajima.item.PolearmWeapon;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentTarget;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public class FanfareEnchantment extends Enchantment {
    public FanfareEnchantment() {
        super(Rarity.UNCOMMON, EnchantmentTarget.WEAPON, new EquipmentSlot[] {EquipmentSlot.MAINHAND});
    }

    public static final Enchantment FANFARE = new FanfareEnchantment();

    @Override
    public boolean isAcceptableItem(ItemStack itemStack) {
        return itemStack.getItem() instanceof CatalystWeapon || itemStack.getItem() instanceof PolearmWeapon;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public void onTargetDamaged(LivingEntity livingEntity, Entity entity, int i) {
        super.onTargetDamaged(livingEntity, entity, i);
    }
}
