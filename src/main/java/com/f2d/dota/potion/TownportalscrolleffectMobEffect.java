package com.f2d.dota.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.SimpleParticleType;

import com.f2d.dota.procedures.TownportalscrolleffectPr2Procedure;
import com.f2d.dota.procedures.TownportalscrolleffectPr1Procedure;
import com.f2d.dota.init.DotaModParticleTypes;
import com.f2d.dota.DotaMod;

public class TownportalscrolleffectMobEffect extends MobEffect {
	public TownportalscrolleffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -13312, ((SimpleParticleType) (DotaModParticleTypes.TOWNPORTALSCROLLPART)));
		this.addAttributeModifier(Attributes.MOVEMENT_SPEED, Identifier.fromNamespaceAndPath(DotaMod.MODID, "effect.townportalscrolleffect_0"), -0.1, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		TownportalscrolleffectPr1Procedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}

	public static void onExpired(MobEffectInstance effectInstance, LivingEntity entity) {
		TownportalscrolleffectPr2Procedure.execute(entity);
	}
}