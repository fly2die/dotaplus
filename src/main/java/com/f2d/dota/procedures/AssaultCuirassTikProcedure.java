package com.f2d.dota.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import com.f2d.dota.init.DotaModMobEffects;

public class AssaultCuirassTikProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(DotaModMobEffects.ASSAULTCUIRASSEFFECT, 60, 0));
	}
}