package com.f2d.dota.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;

import com.f2d.dota.init.DotaModItems;
import com.f2d.dota.DotaMod;

public class ProccesPKMbyModProcedure {
	public static boolean eventResult = true;

	public ProccesPKMbyModProcedure() {
		UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
			if (hand != player.getUsedItemHand())
				return InteractionResult.PASS;
			if (!level.isClientSide()) {
				execute(level, entity.getX(), entity.getY(), entity.getZ(), entity, player);
				boolean result = eventResult;
				eventResult = true;
				return result ? InteractionResult.PASS : InteractionResult.FAIL;
			}
			return InteractionResult.PASS;
		});
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.ABYSSAL_BLADE) {
			if (!(sourceentity instanceof Player _plrCldCheck2 && _plrCldCheck2.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.ABYSSAL_BLADE)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.abyssal_blade")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.abyssal_blade")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.SMALL_GUST, x, (y + 1), z, 8, 0.5, 1, 0.5, 1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.ABYSSAL_BLADE), 400);
				entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 5));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 5));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.DIFFUSAL_BLADE) {
			if (!(sourceentity instanceof Player _plrCldCheck12 && _plrCldCheck12.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.DIFFUSAL_BLADE)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.diffusal_blade")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.diffusal_blade")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.CLOUD, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.DIFFUSAL_BLADE), 200);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.DISPERSER) {
			if (!(sourceentity instanceof Player _plrCldCheck20 && _plrCldCheck20.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.DISPERSER)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.diffusal_blade")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.diffusal_blade")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.CLOUD, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.DISPERSER), 200);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
				if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, 0));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.HEAVENS_HALBERD) {
			if (!(sourceentity instanceof Player _plrCldCheck29 && _plrCldCheck29.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.HEAVENS_HALBERD)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.INFESTED, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.HEAVENS_HALBERD), 200);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 2));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.SKYPIERCER) {
			if (!(sourceentity instanceof Player _plrCldCheck37 && _plrCldCheck37.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.SKYPIERCER)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.INFESTED, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.SKYPIERCER), 200);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 160, 3));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.ORCHID_MALEVOLENCE) {
			if (!(sourceentity instanceof Player _plrCldCheck45 && _plrCldCheck45.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.ORCHID_MALEVOLENCE)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.orchid")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.orchid")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.ITEM_COBWEB, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.ORCHID_MALEVOLENCE), 300);
				DotaMod.queueServerWork(100, () -> {
					{
						Entity _ent = entity;
						if (_ent.level() instanceof ServerLevel _serverLevel) {
							_ent.hurtServer(_serverLevel, new DamageSource(world.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.MAGIC), sourceentity),
									(float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) / 6d));
						}
					}
				});
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.BLOODTHORN) {
			if (!(sourceentity instanceof Player _plrCldCheck56 && _plrCldCheck56.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.BLOODTHORN)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.bloodthorn")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.bloodthorn")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.ITEM_COBWEB, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.BLOODTHORN), 300);
				DotaMod.queueServerWork(100, () -> {
					{
						Entity _ent = entity;
						if (_ent.level() instanceof ServerLevel _serverLevel) {
							_ent.hurtServer(_serverLevel, new DamageSource(world.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.MAGIC), sourceentity),
									(float) ((entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) / 5d));
						}
					}
				});
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.ROD_OF_ATOS) {
			if (!(sourceentity instanceof Player _plrCldCheck67 && _plrCldCheck67.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.ROD_OF_ATOS)))) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.heaven_halberd")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.INFESTED, x, (y + 1), z, 8, 0.5, 1, 0.5, 0.1);
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.ROD_OF_ATOS), 200);
				entity.makeStuckInBlock(Blocks.AIR.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 120, 10));
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.EULS_SCEPTER) {
			if (!(sourceentity instanceof Player _plrCldCheck76 && _plrCldCheck76.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.EULS_SCEPTER)))) {
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.EULS_SCEPTER), 240);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.euls_scepter")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound((entity.getX()), (entity.getY()), (entity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.euls_scepter")), SoundSource.PLAYERS, (float) 0.8,
								(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 50, 10));
				if (entity instanceof Mob _entity)
					_entity.getNavigation().stop();
				entity.push(0, 0.9, 0);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 2, 0.5, 1, 0.5, 0);
				DotaMod.queueServerWork(10, () -> {
					entity.push(0, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 9, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 1), (entity.getZ()), 7, 0.5, 1, 0.5, 0);
				});
				DotaMod.queueServerWork(20, () -> {
					entity.push(0, 0.7, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 9, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 1), (entity.getZ()), 7, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 2), (entity.getZ()), 5, 0.5, 1, 0.5, 0);
				});
				DotaMod.queueServerWork(30, () -> {
					entity.push(0, 0.7, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 9, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 1), (entity.getZ()), 7, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 2), (entity.getZ()), 5, 0.5, 1, 0.5, 0);
				});
				DotaMod.queueServerWork(40, () -> {
					entity.push(0, 0.7, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 9, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 1), (entity.getZ()), 7, 0.5, 1, 0.5, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() - 2), (entity.getZ()), 5, 0.5, 1, 0.5, 0);
				});
				DotaMod.queueServerWork(50, () -> {
					entity.push(0, 0.7, 0);
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.CLOUD, (entity.getX()), (entity.getY() + 0), (entity.getZ()), 2, 0.5, 1, 0.5, 0);
				});
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == DotaModItems.HARPOON) {
			if (!(sourceentity instanceof Player _plrCldCheck150 && _plrCldCheck150.getCooldowns().isOnCooldown(new ItemStack(DotaModItems.HARPOON)))) {
				if (sourceentity instanceof Player _player)
					_player.getCooldowns().addCooldown(new ItemStack(DotaModItems.HARPOON), 200);
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.harpoon")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("dota:item.harpoon")), SoundSource.PLAYERS, (float) 0.8, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
					}
				}
				sourceentity.push((entity.getLookAngle().x), (entity.getLookAngle().y), (entity.getLookAngle().z));
			}
		}
	}
}