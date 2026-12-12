package com.f2d.dota.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import com.f2d.dota.init.DotaModParticleTypes;

public class BlinkDaggerPrProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double targetX = 0;
		double targetY = 0;
		double targetZ = 0;
		double distance = 0;
		distance = 6;
		targetX = entity.getX() + entity.getLookAngle().x * distance;
		targetY = entity.getY() + entity.getLookAngle().y * distance;
		targetZ = entity.getZ() + entity.getLookAngle().z * distance;
		if (!world.getBlockState(BlockPos.containing(targetX, targetY, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 0;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 1, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 1;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 2, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 2;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 3, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 3;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 4, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 4;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 5, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 5;
		} else if (!world.getBlockState(BlockPos.containing(targetX, targetY + 6, targetZ)).canOcclude()) {
			targetY = entity.getY() + entity.getLookAngle().y * distance + 6;
		}
		if (!(entity instanceof Player _plrCldCheck28 && _plrCldCheck28.getCooldowns().isOnCooldown(itemstack))) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.blink_dagger")), SoundSource.PLAYERS, (float) 0.7, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1));
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.blink_dagger")), SoundSource.PLAYERS, (float) 0.7, (float) Mth.nextDouble(RandomSource.create(), 0.9, 1.1), false);
				}
			}
			if (world instanceof ServerLevel _level)
				_level.sendParticles(((SimpleParticleType) (DotaModParticleTypes.BLINKDAGGERPART)), targetX, (targetY + 1), targetZ, 8, 0.5, 1, 0.5, 0.1);
			{
				Entity _ent = entity;
				double _tx = targetX;
				double _ty = targetY;
				double _tz = targetZ;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown(itemstack, 200);
		}
	}
}