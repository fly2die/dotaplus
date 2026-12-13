package com.f2d.dota.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.Block;

public class CrystalIntelligenceBlockBlock extends Block {
	public CrystalIntelligenceBlockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(BlockSoundSets.AMETHYST_BLOCK).strength(1.5f, 10f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BELL));
	}
}