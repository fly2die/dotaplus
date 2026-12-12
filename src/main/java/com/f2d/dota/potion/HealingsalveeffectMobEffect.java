package com.f2d.dota.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.SimpleParticleType;

import com.f2d.dota.procedures.HealingsalveeffectPrProcedure;
import com.f2d.dota.init.DotaModParticleTypes;
import com.f2d.dota.DotaMod;

public class HealingsalveeffectMobEffect extends MobEffect {
	public HealingsalveeffectMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -1, ((SimpleParticleType) (DotaModParticleTypes.HEALINGSALVEPART)));
		this.addAttributeModifier(Attributes.MAX_HEALTH, Identifier.fromNamespaceAndPath(DotaMod.MODID, "effect.healingsalveeffect_0"), 6, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		HealingsalveeffectPrProcedure.execute();
	}
}