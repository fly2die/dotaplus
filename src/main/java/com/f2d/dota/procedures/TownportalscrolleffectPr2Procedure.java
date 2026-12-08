package com.f2d.dota.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

public class TownportalscrolleffectPr2Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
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
	}
}