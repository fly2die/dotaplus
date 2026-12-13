/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Function;

import com.f2d.dota.block.CrystalPowerBlockBlock;
import com.f2d.dota.block.CrystalIntelligenceBlockBlock;
import com.f2d.dota.block.CrystalAgilityBlockBlock;
import com.f2d.dota.DotaMod;

public class DotaModBlocks {
	public static Block CRYSTAL_AGILITY_BLOCK;
	public static Block CRYSTAL_INTELLIGENCE_BLOCK;
	public static Block CRYSTAL_POWER_BLOCK;

	public static void load() {
		CRYSTAL_AGILITY_BLOCK = register("crystal_agility_block", CrystalAgilityBlockBlock::new);
		CRYSTAL_INTELLIGENCE_BLOCK = register("crystal_intelligence_block", CrystalIntelligenceBlockBlock::new);
		CRYSTAL_POWER_BLOCK = register("crystal_power_block", CrystalPowerBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> B register(String name, Function<BlockBehaviour.Properties, B> supplier) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(DotaMod.MODID, name));
		return Registry.register(BuiltInRegistries.BLOCK, key, supplier.apply(BlockBehaviour.Properties.of().setId(key)));
	}
}