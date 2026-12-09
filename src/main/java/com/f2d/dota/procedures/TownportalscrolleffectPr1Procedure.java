package com.f2d.dota.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import com.f2d.dota.DotaMod;

public class TownportalscrolleffectPr1Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.town_portal_scroll")), SoundSource.PLAYERS, (float) 0.6, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.town_portal_scroll")), SoundSource.PLAYERS, (float) 0.6, 1, false);
			}
		}
		DotaMod.queueServerWork(60, () -> {
			{
				Entity _ent = entity;
				double _tx = ((entity instanceof ServerPlayer _player)
						? (_player.getRespawnConfig() != null && (_player.getRespawnConfig().respawnData().dimension().equals(_player.level().dimension()))
								? _player.getRespawnConfig().respawnData().pos().getX()
								: _player.level().getLevelData().getRespawnData().pos().getX())
						: 0);
				double _ty = ((entity instanceof ServerPlayer _player)
						? (_player.getRespawnConfig() != null && (_player.getRespawnConfig().respawnData().dimension().equals(_player.level().dimension()))
								? _player.getRespawnConfig().respawnData().pos().getY()
								: _player.level().getLevelData().getRespawnData().pos().getY())
						: 0);
				double _tz = ((entity instanceof ServerPlayer _player)
						? (_player.getRespawnConfig() != null && (_player.getRespawnConfig().respawnData().dimension().equals(_player.level().dimension()))
								? _player.getRespawnConfig().respawnData().pos().getZ()
								: _player.level().getLevelData().getRespawnData().pos().getZ())
						: 0);
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
		});
	}
}