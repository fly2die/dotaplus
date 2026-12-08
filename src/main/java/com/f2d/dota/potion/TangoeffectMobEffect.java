package com.f2d.dota.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.particles.SimpleParticleType;

import com.f2d.dota.init.DotaModParticleTypes;
import com.f2d.dota.DotaMod;

public class TangoeffectMobEffect extends MobEffect {
	public TangoeffectMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -13369498, ((SimpleParticleType) (DotaModParticleTypes.TANGOPART)));
		this.addAttributeModifier(Attributes.MAX_HEALTH, Identifier.fromNamespaceAndPath(DotaMod.MODID, "effect.tangoeffect_0"), 2, AttributeModifier.Operation.ADD_VALUE);
	}
}