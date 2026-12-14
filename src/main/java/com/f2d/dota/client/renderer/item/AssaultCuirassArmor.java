package com.f2d.dota.client.renderer.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.Identifier;
import net.minecraft.client.resources.model.EquipmentClientInfo;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

import com.f2d.dota.init.DotaModItems;
import com.f2d.dota.init.DotaModArmorModels;

@Environment(EnvType.CLIENT)
public class AssaultCuirassArmor {
	public static void clientLoad() {
		DotaModArmorModels.ARMOR_MODELS.put(DotaModItems.ASSAULT_CUIRASS_CHESTPLATE, new DotaModArmorModels.ArmorModel() {
			private final Identifier armorTexture = Identifier.parse("dota:textures/entity/equipment/humanoid/assault_cuirass_layer_1.png");

			@Override
			public Identifier getArmorTexture(ItemStack stack, EquipmentClientInfo.LayerType type, EquipmentClientInfo.Layer layer, Identifier original) {
				return armorTexture;
			}
		});
	}
}