/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.f2d.dota.client.particle.TownportalscrollpartParticle;
import com.f2d.dota.client.particle.TangopartParticle;
import com.f2d.dota.client.particle.HealingsalvepartParticle;
import com.f2d.dota.client.particle.EnchantedmangopartParticle;
import com.f2d.dota.client.particle.BlinkdaggerpartParticle;

@Environment(EnvType.CLIENT)
public class DotaModParticles {
	public static void clientLoad() {
		ParticleProviderRegistry.getInstance().register(DotaModParticleTypes.TANGOPART, TangopartParticle::provider);
		ParticleProviderRegistry.getInstance().register(DotaModParticleTypes.TOWNPORTALSCROLLPART, TownportalscrollpartParticle::provider);
		ParticleProviderRegistry.getInstance().register(DotaModParticleTypes.BLINKDAGGERPART, BlinkdaggerpartParticle::provider);
		ParticleProviderRegistry.getInstance().register(DotaModParticleTypes.ENCHANTEDMANGOPART, EnchantedmangopartParticle::provider);
		ParticleProviderRegistry.getInstance().register(DotaModParticleTypes.HEALINGSALVEPART, HealingsalvepartParticle::provider);
	}
}