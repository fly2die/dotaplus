/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder;

import java.util.function.Supplier;

import com.f2d.dota.potion.TownportalscrolleffectMobEffect;
import com.f2d.dota.potion.TangoeffectMobEffect;
import com.f2d.dota.potion.HealingsalveeffectMobEffect;
import com.f2d.dota.potion.EnchantedmangoeffectMobEffect;
import com.f2d.dota.potion.AssaultcuirasseffectMobEffect;
import com.f2d.dota.DotaMod;

public class DotaModMobEffects {
	public static Holder<MobEffect> TANGOEFFECT;
	public static Holder<MobEffect> TOWNPORTALSCROLLEFFECT;
	public static Holder<MobEffect> ENCHANTEDMANGOEFFECT;
	public static Holder<MobEffect> HEALINGSALVEEFFECT;
	public static Holder<MobEffect> ASSAULTCUIRASSEFFECT;

	public static void load() {
		TANGOEFFECT = register("tangoeffect", TangoeffectMobEffect::new);
		TOWNPORTALSCROLLEFFECT = register("townportalscrolleffect", TownportalscrolleffectMobEffect::new);
		ENCHANTEDMANGOEFFECT = register("enchantedmangoeffect", EnchantedmangoeffectMobEffect::new);
		HEALINGSALVEEFFECT = register("healingsalveeffect", HealingsalveeffectMobEffect::new);
		ASSAULTCUIRASSEFFECT = register("assaultcuirasseffect", AssaultcuirasseffectMobEffect::new);
	}

	private static Holder<MobEffect> register(String registryname, Supplier<MobEffect> element) {
		return Holder.direct(Registry.register(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(DotaMod.MODID, registryname), element.get()));
	}
}