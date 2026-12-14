package com.f2d.dota.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;

import com.f2d.dota.DotaMod;

public class AssaultcuirasseffectMobEffect extends MobEffect {
	public AssaultcuirasseffectMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -13369447);
		this.addAttributeModifier(Attributes.ATTACK_SPEED, Identifier.fromNamespaceAndPath(DotaMod.MODID, "effect.assaultcuirasseffect_0"), 1, AttributeModifier.Operation.ADD_VALUE);
	}
}