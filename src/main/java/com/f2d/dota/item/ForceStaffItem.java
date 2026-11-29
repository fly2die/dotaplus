package com.f2d.dota.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;

import com.f2d.dota.procedures.ForceStaffPrProcedure;

public class ForceStaffItem extends Item {
	public ForceStaffItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).durability(350));
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		ForceStaffPrProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, entity.getItemInHand(hand));
		return ar;
	}
}