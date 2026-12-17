package com.f2d.dota.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;

import com.f2d.dota.DotaMod;

public class GlimmercapeeffectMobEffect extends MobEffect {
	public GlimmercapeeffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -16743750);
		this.addAttributeModifier(Attributes.MAX_HEALTH, Identifier.fromNamespaceAndPath(DotaMod.MODID, "effect.glimmercapeeffect_0"), 6, AttributeModifier.Operation.ADD_VALUE);
	}
}