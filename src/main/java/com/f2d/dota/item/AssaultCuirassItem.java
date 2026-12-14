package com.f2d.dota.item;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.Consumer;
import java.util.Map;

import com.f2d.dota.procedures.AssaultCuirassTikProcedure;

public abstract class AssaultCuirassItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(33, Map.of(ArmorType.BOOTS, 0, ArmorType.LEGGINGS, 0, ArmorType.CHESTPLATE, 8, ArmorType.HELMET, 0, ArmorType.BODY, 8), 15,
			BuiltInRegistries.SOUND_EVENT.wrapAsHolder(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.armor.equip_netherite"))), 2f, 0f, TagKey.create(Registries.ITEM, Identifier.parse("dota:assault_cuirass_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("dota:assault_cuirass")));

	private AssaultCuirassItem(Item.Properties properties) {
		super(properties);
	}

	public static class Chestplate extends AssaultCuirassItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE).rarity(Rarity.RARE));
		}

		@Override
		public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> componentConsumer, TooltipFlag flag) {
			super.appendHoverText(itemstack, context, tooltipDisplay, componentConsumer, flag);
			componentConsumer.accept(Component.translatable("item.dota.assault_cuirass_chestplate.description_0"));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				AssaultCuirassTikProcedure.execute(entity);
			}
		}
	}
}