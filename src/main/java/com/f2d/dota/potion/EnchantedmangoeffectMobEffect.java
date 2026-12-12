package com.f2d.dota.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class EnchantedmangoeffectMobEffect extends InstantaneousMobEffect {
	public EnchantedmangoeffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -1);
		this.withSoundOnAdded(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.enchanted_mango")));
	}
}