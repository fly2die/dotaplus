package com.f2d.dota.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import com.f2d.dota.init.DotaModParticleTypes;
import com.f2d.dota.init.DotaModMobEffects;

public class EnchantedMangoPrProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) > (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 2) {
			if (entity instanceof LivingEntity _entity)
				_entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) + 2);
		} else {
			if (entity instanceof LivingEntity _entity)
				_entity.setHealth(entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1);
		}
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(DotaModMobEffects.ENCHANTEDMANGOEFFECT, 20, 0));
		if (world instanceof ServerLevel _level)
			_level.sendParticles(((SimpleParticleType) (DotaModParticleTypes.ENCHANTEDMANGOPART)), x, y, z, 8, 0.5, 0.5, 0.5, 0.1);
	}
}