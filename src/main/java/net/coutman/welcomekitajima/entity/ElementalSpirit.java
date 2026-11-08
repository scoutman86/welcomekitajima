package net.coutman.welcomekitajima.entity;

import io.github.xrickastley.sevenelements.component.ElementComponent;
import io.github.xrickastley.sevenelements.element.Element;
import io.github.xrickastley.sevenelements.element.ElementalApplication;
import io.github.xrickastley.sevenelements.element.ElementalApplications;
import io.github.xrickastley.sevenelements.element.InternalCooldownContext;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.FlyGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class ElementalSpirit extends AllayEntity {
    private final Element element;

    public ElementalSpirit(EntityType<? extends AllayEntity> entityType, World level, Element element) {
        super(entityType, level);
        this.element = element;
    }

    public Element getElement() {
        return this.element;
    }

    private static class ElementalAuraApplicationGoal extends Goal {
        private final ElementalSpirit elementalSpirit;

        public ElementalAuraApplicationGoal(ElementalSpirit elementalSpirit) {
            this.elementalSpirit = elementalSpirit;
        }

        @Override
        public boolean canStart() {
            return this.elementalSpirit != null;
        }

        @Override
        @SuppressWarnings("all")
        public void start() {
            LivingEntity auraTarget = this.elementalSpirit;
            if (auraTarget != null) {
                ElementComponent component = ElementComponent.KEY.get(auraTarget);
                ElementalApplication application = ElementalApplications.gaugeUnits(
                        auraTarget,
                        this.elementalSpirit.getElement(),
                        16384.0,
                        true
                );
                component.addElementalApplication(application, InternalCooldownContext.ofNone());
            }
        }
    }

    // imported from Java 1.20.1's codebase
    /*
    class ElementalSpiritChargeAttackGoal extends Goal {
        public ElementalSpiritChargeAttackGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity $$0 = ElementalSpirit.this.getTarget();
            if ($$0 != null && $$0.isAlive() && !ElementalSpirit.this.getMoveControl().hasWanted() && ElementalSpirit.this.random.nextInt(reducedTickDelay(7)) == 0) {
                return ElementalSpirit.this.distanceToSqr($$0) > 4.0;
            } else {
                return false;
            }
        }

        @Override
        public boolean canContinueToUse() {
            return ElementalSpirit.this.getMoveControl().hasWanted() && ElementalSpirit.this.isCharging() && ElementalSpirit.this.getTarget() != null && ElementalSpirit.this.getTarget().isAlive();
        }

        @Override
        public void start() {
            LivingEntity $$0 = ElementalSpirit.this.getTarget();
            if ($$0 != null) {
                Vec3 $$1 = $$0.getEyePosition();
                ElementalSpirit.this.moveControl.setWantedPosition($$1.x, $$1.y, $$1.z, 1.0);
            }

            ElementalSpirit.this.setIsCharging(true);
            ElementalSpirit.this.playSound(SoundEvents.VEX_CHARGE, 1.0F, 1.0F);
        }

        @Override
        public void stop() {
            ElementalSpirit.this.setIsCharging(false);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity $$0 = ElementalSpirit.this.getTarget();
            if ($$0 != null) {
                if (ElementalSpirit.this.getBoundingBox().intersects($$0.getBoundingBox())) {
                    ElementalSpirit.this.doHurtTarget($$0);
                    ElementalSpirit.this.setIsCharging(false);
                } else {
                    double $$1 = ElementalSpirit.this.distanceToSqr($$0);
                    if ($$1 < 9.0) {
                        Vec3 $$2 = $$0.getEyePosition();
                        ElementalSpirit.this.moveControl.setWantedPosition($$2.x, $$2.y, $$2.z, 1.0);
                    }
                }
            }
        }
    }
     */

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        return ActionResult.PASS;
    }

    @Override
    public boolean canPickUpLoot() {
        return false;
    }

    @Override
    public boolean canPickupItem(ItemStack stack) {
        return false;
    }

    private static class ResetTargetGoal extends Goal {
        private final ElementalSpirit elementalSpirit;

        public ResetTargetGoal(ElementalSpirit elementalSpirit) {
            this.elementalSpirit = elementalSpirit;
        }

        @Override
        public boolean canStart() {
            LivingEntity target = this.elementalSpirit.getTarget();
            return target != null && !target.isAlive();
        }

        @Override
        public void start() {
            this.elementalSpirit.setTarget(null);
            this.elementalSpirit.getNavigation().startMovingAlong((Path) null, 0);
        }
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new ElementalAuraApplicationGoal(this));
        this.goalSelector.add(1, new SwimGoal(this));
        // this.goalSelector.addGoal(2, new ElementalSpiritChargeAttackGoal());
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.add(3, new FlyGoal(this, 1.0D));
        this.goalSelector.add(4, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(5, new LookAroundGoal(this));

        this.targetSelector.add(0, new ElementalSpirit.ResetTargetGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    public static DefaultAttributeContainer.Builder createAllayAttributes() {
        return AllayEntity.createAllayAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 10.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.2D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2.0D);
    }
}
