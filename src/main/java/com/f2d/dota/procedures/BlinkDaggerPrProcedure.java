package com.f2d.dota.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;

public class BlinkDaggerPrProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double targetX = 0;
		double targetY = 0;
		double targetZ = 0;
		double distance = 0;
		distance = 8;
		targetX = entity.getX() + entity.getLookAngle().x * distance;
		targetY = entity.getY() + entity.getLookAngle().y * distance;
		targetZ = entity.getZ() + entity.getLookAngle().z * distance;
		if (!(entity instanceof Player _plrCldCheck7 && _plrCldCheck7.getCooldowns().isOnCooldown(itemstack))) {
			if (!world.getBlockState(BlockPos.containing(targetX, targetY, targetZ)).canOcclude()) {
				{
					Entity _ent = entity;
					double _tx = targetX;
					double _ty = targetY;
					double _tz = targetZ;
					_ent.teleportTo(_tx, _ty, _tz);
					if (_ent instanceof ServerPlayer _serverPlayer)
						_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
				}
			}
		}
	}
}