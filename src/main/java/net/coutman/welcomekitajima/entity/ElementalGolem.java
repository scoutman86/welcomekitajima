package net.coutman.welcomekitajima.entity;

import io.github.xrickastley.sevenelements.component.ElementComponent;
import io.github.xrickastley.sevenelements.element.Element;
import io.github.xrickastley.sevenelements.element.ElementalApplication;
import io.github.xrickastley.sevenelements.element.ElementalApplications;
import io.github.xrickastley.sevenelements.element.InternalCooldownContext;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class ElementalGolem extends IronGolemEntity {
    private final Element element;

    public ElementalGolem(EntityType<? extends IronGolemEntity> entityType, World level, Element element) {
        super(entityType, level);
        this.element = element;
    }

    public Element getElement() {
        return this.element;
    }

    private static class ElementalAuraApplicationGoal extends Goal {
        private final ElementalGolem elementalGolem;

        public ElementalAuraApplicationGoal(ElementalGolem elementalGolem) {
            this.elementalGolem = elementalGolem;
        }

        @Override
        public boolean canStart() {
            return this.elementalGolem != null;
        }

        @Override
        @SuppressWarnings("all")
        public void start() {
            LivingEntity auraTarget = this.elementalGolem;
            if (auraTarget != null) {
                ElementComponent component = ElementComponent.KEY.get(auraTarget);
                ElementalApplication application = ElementalApplications.gaugeUnits(
                        auraTarget,
                        this.elementalGolem.getElement(),
                        16384.0,
                        true
                );
                component.addElementalApplication(application, InternalCooldownContext.ofNone());
            }
        }
    }

    private static class ResetTargetGoal extends Goal {
        private final ElementalGolem elementalGolem;

        public ResetTargetGoal(ElementalGolem elementalGolem) {
            this.elementalGolem = elementalGolem;
        }

        @Override
        public boolean canStart() {
            LivingEntity target = this.elementalGolem.getTarget();
            return target != null && !target.isAlive();
        }

        @Override
        public void start() {
            this.elementalGolem.setTarget(null);
            this.elementalGolem.getNavigation().startMovingAlong((Path) null, 0);
        }
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new ElementalAuraApplicationGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.add(2, new WanderAroundFarGoal(this, 1.0D));
        this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(4, new LookAroundGoal(this));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 1));

        this.targetSelector.add(0, new ElementalGolem.ResetTargetGoal(this));
        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    public static DefaultAttributeContainer.Builder createIronGolemAttributes() {
        return IronGolemEntity.createIronGolemAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 5.0D);
    }
}
