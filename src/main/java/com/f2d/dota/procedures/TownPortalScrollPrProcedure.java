package com.f2d.dota.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import com.f2d.dota.init.DotaModMobEffects;

public class TownPortalScrollPrProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof Player _player)
			_player.getCooldowns().addCooldown(itemstack, 1200);
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(DotaModMobEffects.TOWNPORTALSCROLLEFFECT, 60, 0));
		if (!(entity instanceof Player _plr3 && _plr3.getAbilities().instabuild)) {
			itemstack.shrink(1);
		}
	}
}