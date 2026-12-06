package net.coutman.welcomekitajima.block.entity;

import net.coutman.welcomekitajima.init.BlockEntityRegistry;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class Cryoculus extends BlockEntity implements BlockEntityTicker<Cryoculus>, GeoBlockEntity {
    protected static final RawAnimation SPIN = RawAnimation.begin().thenLoop("spin");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public Cryoculus(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.CRYOCULUS, pos, state);
    }

    // from decompiled beacon code
    public static void playSound(World world, BlockPos pos, SoundEvent soundEvent) {
        world.playSound(null, pos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    public void tick(World world, BlockPos pos, BlockState state, Cryoculus cryoculus) {
        if (world.getTime() % 80L == 0L) {
            playSound(world, pos, SoundEvents.BLOCK_BEACON_AMBIENT);
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, this::deployAnimController));
    }

    protected <E extends Cryoculus>PlayState deployAnimController(final AnimationState<E> state) {
        return state.setAndContinue(SPIN);
    }
}
