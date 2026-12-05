package com.f2d.dota.item;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.Map;

public abstract class SplintmailItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(30, Map.of(ArmorType.BOOTS, 0, ArmorType.LEGGINGS, 0, ArmorType.CHESTPLATE, 8, ArmorType.HELMET, 0, ArmorType.BODY, 8), 9,
			BuiltInRegistries.SOUND_EVENT.wrapAsHolder(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("item.armor.equip_iron"))), 1.5f, 0f, TagKey.create(Registries.ITEM, Identifier.parse("dota:splintmail_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("dota:splintmail")));

	private SplintmailItem(Item.Properties properties) {
		super(properties);
	}

	public static class Chestplate extends SplintmailItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE).rarity(Rarity.UNCOMMON));
		}
	}
}