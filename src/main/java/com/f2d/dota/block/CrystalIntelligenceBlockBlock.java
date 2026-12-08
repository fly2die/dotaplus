package com.f2d.dota.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;

public class CrystalIntelligenceBlockBlock extends Block {
	public CrystalIntelligenceBlockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.AMETHYST).strength(1.5f, 10f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BELL));
	}
}