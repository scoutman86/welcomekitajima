package net.coutman.welcomekitajima.entity;

import net.coutman.welcomekitajima.WelcomeKitajima;
import net.coutman.welcomekitajima.item.*;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LongDoorInteractGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.*;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.entity.*;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.mob.*;
import net.minecraft.item.*;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;

public class ACCGrunt extends HostileEntity implements RangedAttackMob {
    private final ProjectileAttackGoal bowAttackGoal = new ProjectileAttackGoal(this, 1.0D, 60, 15.0F);
    private final MeleeAttackGoal meleeAttackGoal = new MeleeAttackGoal(this, 1.2D, false);

    private static final TrackedData<String> DATA_ID_TYPE_VARIANT =
            DataTracker.registerData(ACCGrunt.class, TrackedDataHandlerRegistry.STRING);

    public ACCGrunt(EntityType<? extends HostileEntity> entityType, World level) {
        super(entityType, level);
    }

    @Override
    public boolean isAttacking() {
        return this.isBow() || super.isAttacking();
    }

    public boolean isBow() {
        return this.getMainHandStack().getItem() instanceof net.minecraft.item.BowItem;
    }

    @Override
    public void equipStack(EquipmentSlot slot, ItemStack stack) {
        super.equipStack(slot, stack);
        if (!this.getWorld().isClient && slot == EquipmentSlot.MAINHAND) {
            this.reassessWeaponGoal();
        }
    }

    public void reassessWeaponGoal() {
        if (!this.getWorld().isClient) {
            this.goalSelector.remove(this.meleeAttackGoal);
            this.goalSelector.remove(this.bowAttackGoal);

            ItemStack itemstack = this.getMainHandStack();
            if (this.isBow()) {
                this.goalSelector.add(1, this.bowAttackGoal);
            } else {
                this.goalSelector.add(1, this.meleeAttackGoal);
            }
        }
    }

    private static class ResetTargetGoal extends Goal {
        private final ACCGrunt grunt;

        public ResetTargetGoal(ACCGrunt grunt) {
            this.grunt = grunt;
        }

        @Override
        public boolean canStart() {
            LivingEntity target = this.grunt.getTarget();
            return target != null && !target.isAlive();
        }

        @Override
        public void start() {
            this.grunt.setTarget(null);
            this.grunt.getNavigation().startMovingAlong((Path) null, 0);
        }
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 1.0D));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(4, new LongDoorInteractGoal(this, true));
        this.goalSelector.add(5, new LookAroundGoal(this));
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 1));

        this.targetSelector.add(0, new ResetTargetGoal(this));
        this.targetSelector.add(1, new RevengeGoal(this, ACCGrunt.class).setGroupRevenge());
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3.0D);
    }

    @Override
    protected void initDataTracker() {
        super.initDataTracker();
        this.dataTracker.startTracking(DATA_ID_TYPE_VARIANT, "pyro");
    }

    @Override
    public void attack(LivingEntity target, float pullProgress) {
        PersistentProjectileEntity arrow = ProjectileUtil.createArrowProjectile(this, new ItemStack(Items.ARROW), pullProgress);

        double d0 = target.getX() - this.getX();
        double d1 = target.getBodyY(0.3333333333333333D) - arrow.getY();
        double d2 = target.getZ() - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);

        arrow.setVelocity(d0, d1 + d3 * 0.20000000298023224D, d2, 1.6F, (float)(14 - this.getWorld().getDifficulty().getId() * 4));

        this.playSound(SoundEvents.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));

        this.getWorld().spawnEntity(arrow);
    }

    public ElementalVariance getVariant() {
        return ElementalVariance.byId(this.dataTracker.get(DATA_ID_TYPE_VARIANT));
    }

    public void setVariant(ElementalVariance variant) {
        this.dataTracker.set(DATA_ID_TYPE_VARIANT, variant.getId());
    }

    protected Identifier getDefaultLootTableResourceLocation() {
        return new Identifier(WelcomeKitajima.MODID, "entities/acc_grunt");
    }

    @Nullable
    @Override
    public EntityData initialize(ServerWorldAccess level, LocalDifficulty difficulty,
                                        SpawnReason spawnType, @Nullable EntityData spawnGroupData,
                                        @Nullable NbtCompound powerTag) {

        EntityData data = super.initialize(level, difficulty, spawnType, spawnGroupData, powerTag);
        Random random = level.getRandom();

        Item[] randomWeapons = {
                SwordWeapon.SWORD_REGISTRY.get("silver_blade"),
                Items.BOW,
                ClaymoreWeapon.CLAYMORE_REGISTRY.get("shining_greatsword"),
                PolearmWeapon.POLEARM_REGISTRY.get("pearlescent_staff")
        };

        Item selectedItem = randomWeapons[this.getRandom().nextInt(randomWeapons.length)];

        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Objects.requireNonNullElse(selectedItem, Items.IRON_AXE)));

        this.setEquipmentDropChance(EquipmentSlot.MAINHAND, 0.0F);

        if (spawnType == SpawnReason.NATURAL || spawnType == SpawnReason.SPAWNER || spawnType == SpawnReason.SPAWN_EGG || spawnType == SpawnReason.COMMAND) {
            ElementalVariance randomVariant = ElementalVariance.values()[random.nextInt(ElementalVariance.values().length)];
            this.setVariant(randomVariant);
        }

        this.reassessWeaponGoal();

        return data;
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound compound) {
        super.writeCustomDataToNbt(compound);
        compound.putString("Variant", this.getVariant().getId());
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound compound) {
        super.readCustomDataFromNbt(compound);
        this.setVariant(ElementalVariance.byId(compound.getString("Variant")));
    }
}