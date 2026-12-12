/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.Registry;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;

import com.f2d.dota.DotaMod;

public class DotaModParticleTypes {
	public static final SimpleParticleType TANGOPART = FabricParticleTypes.simple();
	public static final SimpleParticleType TOWNPORTALSCROLLPART = FabricParticleTypes.simple();
	public static final SimpleParticleType BLINKDAGGERPART = FabricParticleTypes.simple();
	public static final SimpleParticleType ENCHANTEDMANGOPART = FabricParticleTypes.simple();
	public static final SimpleParticleType HEALINGSALVEPART = FabricParticleTypes.simple();

	public static void load() {
		register("tangopart", TANGOPART);
		register("townportalscrollpart", TOWNPORTALSCROLLPART);
		register("blinkdaggerpart", BLINKDAGGERPART);
		register("enchantedmangopart", ENCHANTEDMANGOPART);
		register("healingsalvepart", HEALINGSALVEPART);
	}

	private static void register(String registryname, SimpleParticleType element) {
		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(DotaMod.MODID, registryname), element);
	}
}