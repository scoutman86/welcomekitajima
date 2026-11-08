package net.coutman.welcomekitajima.entity;

import io.github.xrickastley.sevenelements.element.ElementalDamageSource;
import io.github.xrickastley.sevenelements.element.ElementalApplication;
import io.github.xrickastley.sevenelements.element.ElementalApplications;
import io.github.xrickastley.sevenelements.element.InternalCooldownContext;
import io.github.xrickastley.sevenelements.interfaces.InfusableProjectile;
import io.github.xrickastley.sevenelements.component.ElementalInfusionComponent;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.enchantment.FanfareEnchantment;
import net.coutman.welcomekitajima.init.EntityRegistry;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import java.util.Optional;

import org.joml.Vector3f;

public class CatalystProjectile extends ProjectileEntity implements InfusableProjectile {
    private static final TrackedData<ItemStack> DATA_ITEM_STACK =
            DataTracker.registerData(CatalystProjectile.class, TrackedDataHandlerRegistry.ITEM_STACK);

    private int maxBeamAge = 20;

    private ParticleEffect getElementalParticle() {
        Vector3f color = switch (this.getInfusedElementId()) {
            case "pyro"    -> new Vector3f(0.93f, 0.62f, 0.22f);
            case "hydro"   -> new Vector3f(0.39f, 0.79f, 0.96f);
            case "anemo"   -> new Vector3f(0.569f, 0.98f, 0.82f);
            case "electro" -> new Vector3f(0.84f, 0.62f, 0.97f);
            case "dendro"  -> new Vector3f(0.38f, 0.82f, 0.38f);
            case "cryo"    -> new Vector3f(0.68f, 0.99f, 1.0f);
            case "geo"     -> new Vector3f(0.97f, 0.81f, 0.47f);
            default        -> new Vector3f(1.0F, 1.0F, 1.0F);
        };
        return new DustParticleEffect(color, 1.0F);
    }

    private void spawnDeathParticles() {
        if (this.getWorld() instanceof ServerWorld serverLevel) {
            ParticleEffect particle = this.getElementalParticle();

            serverLevel.spawnParticles(
                    particle,
                    this.getX(),
                    this.getY() + 0.2,
                    this.getZ(),
                    20,
                    0.1D, 0.1D, 0.1D,
                    0.15D
            );
        }
    }

    public CatalystProjectile(EntityType<? extends CatalystProjectile> entityType, World level) {
        super(entityType, level);
        this.noClip = false;
    }

    public CatalystProjectile(World level, LivingEntity owner) {
        this(EntityRegistry.CATALYST_PROJECTILE, level);
        this.setOwner(owner);
        this.setPosition(owner.getX(), owner.getEyeY() - 0.4D, owner.getZ());
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(DATA_ITEM_STACK, ItemStack.EMPTY);
    }

    public ItemStack getItemStack() {
        return this.dataTracker.get(DATA_ITEM_STACK);
    }

    public void setItemStack(ItemStack stack) {
        this.dataTracker.set(DATA_ITEM_STACK, stack.copy());
    }

    @Override
    public boolean hasNoGravity() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getWorld().isClient) {
            this.getWorld().addParticle(
                    this.getElementalParticle(),
                    this.getX(),
                    this.getY() + 0.2,
                    this.getZ(),
                    0.0, 0.0, 0.0
            );
        }

        HitResult hitResult = ProjectileUtil.getCollision(this, this::canHit);
        if (hitResult.getType() != HitResult.Type.MISS) {
            this.onCollision(hitResult);
        }

        Vec3d velocity = this.getVelocity();
        this.setPosition(this.getX() + velocity.x, this.getY() + velocity.y, this.getZ() + velocity.z);

        if (!this.getWorld().isClient && this.age >= this.maxBeamAge) {
            this.spawnDeathParticles();
            this.discard();
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient && hitResult.getType() != HitResult.Type.MISS) {
            this.spawnDeathParticles();
            this.discard();
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity target = entityHitResult.getEntity();
        Entity owner = this.getOwner();

        if (!this.getWorld().isClient && target instanceof LivingEntity livingTarget && owner instanceof PlayerEntity betterOwner) {
            ItemStack catalystOrigin = getItemStack();
            int fanfareLevel = 0;
            if (catalystOrigin != null && !catalystOrigin.isEmpty()) {
                fanfareLevel = EnchantmentHelper.getLevel(FanfareEnchantment.FANFARE, catalystOrigin);
            }

            float baseDMG = 3.0F;
            float dmgBonus = 1.5F;
            float dmg = baseDMG + (fanfareLevel * dmgBonus);

            var baseDamageSource = getDamageSources().playerAttack(betterOwner);

            var infusedDamageSource = this.sevenelements$attemptInfusion(baseDamageSource, target);

            if (infusedDamageSource.isPresent()) {
                livingTarget.damage(infusedDamageSource.get(), dmg);
            } else {
                livingTarget.damage(baseDamageSource, dmg);
            }

            this.discard();
        }
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound tag) {
        super.readCustomDataFromNbt(tag);
        this.maxBeamAge = tag.getInt("MaxAge");
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound tag) {
        super.writeCustomDataToNbt(tag);
        tag.putInt("MaxAge", this.maxBeamAge);
    }

    @Override
    public Packet<ClientPlayPacketListener> createSpawnPacket() {
        return new EntitySpawnS2CPacket(this);
    }

    // residual from when based on the snowball
    @Override
    public void sevenelements$setOriginStack(ItemStack originStack) {
        this.setItemStack(originStack);
    }

    public String getInfusedElementId() {
        ItemStack stack = this.getItemStack();
        if (stack.isEmpty()) {
            return "none";
        }

        ElementalInfusionComponent component = ElementalInfusionComponent.get(stack);
        if (component == null || !component.hasElementalInfusion()) {
            return "none";
        }

        return component.getElement().name().toLowerCase();
    }

    @Override
    public Optional<ElementalDamageSource> sevenelements$attemptInfusion(DamageSource source, Entity target) {
        if (!(target instanceof LivingEntity livingTarget) || !(source.getAttacker() instanceof LivingEntity attacker)) {
            return Optional.empty();
        }

        ItemStack stack = this.getItemStack();
        if (stack.isEmpty()) {
            return Optional.empty();
        }

        @Nullable ElementalInfusionComponent infusionComponent = ElementalInfusionComponent.get(stack);

        if ((infusionComponent == null || !infusionComponent.hasElementalInfusion())) {
            return Optional.empty();
        }

        if (infusionComponent == null || !infusionComponent.hasElementalInfusion()) {
            return Optional.empty();
        }

        return Optional.of(
                new ElementalDamageSource(
                        source,
                        infusionComponent.getElementalInfusion(livingTarget),
                        infusionComponent.internalCooldown().build(attacker)
                )
        );
    }
}