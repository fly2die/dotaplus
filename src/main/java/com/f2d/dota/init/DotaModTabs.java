/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.f2d.dota.DotaMod;

public class DotaModTabs {
	public static ResourceKey<CreativeModeTab> TAB_CREATIVE_TAB_DOTA = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(DotaMod.MODID, "creative_tab_dota"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_CREATIVE_TAB_DOTA,
				CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("item_group.dota.creative_tab_dota")).icon(() -> new ItemStack(DotaModItems.AGHANIMS_SCEPTER)).displayItems((parameters, tabData) -> {
					tabData.accept(DotaModItems.AGHANIMS_SCEPTER);
					tabData.accept(DotaModItems.ABYSSAL_BLADE);
					tabData.accept(DotaModItems.BATTLE_FURY);
					tabData.accept(DotaModItems.BLOODTHORN);
					tabData.accept(DotaModItems.BUTTERFLY);
					tabData.accept(DotaModItems.CRYSTALYS);
					tabData.accept(DotaModItems.DAEDALUS);
					tabData.accept(DotaModItems.DEMON_EDGE);
					tabData.accept(DotaModItems.DESOLATOR);
					tabData.accept(DotaModItems.DIFFUSAL_BLADE);
					tabData.accept(DotaModItems.DISPERSER);
					tabData.accept(DotaModItems.DIVINE_RAPIER);
					tabData.accept(DotaModItems.DRAGON_LANCE);
					tabData.accept(DotaModItems.ECHO_SABRE);
					tabData.accept(DotaModItems.FALCONE_BLADE);
					tabData.accept(DotaModItems.HARPOON);
					tabData.accept(DotaModItems.HEAVENS_HALBERD);
					tabData.accept(DotaModItems.MONKEY_KING_BAR);
					tabData.accept(DotaModItems.PARASMA);
					tabData.accept(DotaModItems.RADIANCE);
					tabData.accept(DotaModItems.SATANIC);
					tabData.accept(DotaModItems.SHADOW_BLADE);
					tabData.accept(DotaModItems.SILVER_EDGE);
					tabData.accept(DotaModItems.SKULL_BASHER);
					tabData.accept(DotaModItems.SKYPIERCER);
					tabData.accept(DotaModItems.WITCH_BLADE);
					tabData.accept(DotaModItems.QUELLING_AXE);
					tabData.accept(DotaModItems.TANGO);
					tabData.accept(DotaModItems.ENCHANTED_MANGO);
					tabData.accept(DotaModItems.HEALING_SALVE);
					tabData.accept(DotaModItems.TOWN_PORTAL_SCROLL);
					tabData.accept(DotaModItems.BLADES_ATTACK);
					tabData.accept(DotaModItems.BLITZ_KNUCKLES);
					tabData.accept(DotaModItems.BROADSWORD);
					tabData.accept(DotaModItems.CLAYMORE);
					tabData.accept(DotaModItems.MITHRIL_HAMMER);
					tabData.accept(DotaModItems.SACRED_RELIC);
					tabData.accept(DotaModItems.JAVELIN);
					tabData.accept(DotaModItems.QUARTERSTAFF);
					tabData.accept(DotaModItems.OBLIVION_STAFF);
					tabData.accept(DotaModItems.ROD_OF_ATOS);
					tabData.accept(DotaModItems.ORCHID_MALEVOLENCE);
					tabData.accept(DotaModItems.BLINK_DAGGER);
					tabData.accept(DotaModItems.EULS_SCEPTER);
					tabData.accept(DotaModItems.FORCE_STAFF);
					tabData.accept(DotaModItems.TALISMAN_OF_EVASION);
					tabData.accept(DotaModItems.CHAINMAILDOTA_CHESTPLATE);
					tabData.accept(DotaModItems.SPLINTMAIL_CHESTPLATE);
					tabData.accept(DotaModItems.PLATEMAIL_CHESTPLATE);
					tabData.accept(DotaModItems.BLADE_MAIL_CHESTPLATE);
					tabData.accept(DotaModItems.ASSAULT_CUIRASS_CHESTPLATE);
					tabData.accept(DotaModBlocks.DEEPSLATE_CRYSTAL_GLORY.asItem());
					tabData.accept(DotaModBlocks.DEEPSLATE_CRYSTAL_ALMIGHTY.asItem());
					tabData.accept(DotaModBlocks.DEEPSLATE_CRYSTAL_AGILITYA.asItem());
					tabData.accept(DotaModBlocks.CRYSTAL_AGILITY_BLOCK.asItem());
					tabData.accept(DotaModBlocks.DEEPSLATE_CRYSTAL_INTELLIGENCE.asItem());
					tabData.accept(DotaModBlocks.CRYSTAL_INTELLIGENCE_BLOCK.asItem());
					tabData.accept(DotaModBlocks.DEEPSLATE_CRYSTAL_POWER.asItem());
					tabData.accept(DotaModBlocks.CRYSTAL_POWER_BLOCK.asItem());
					tabData.accept(DotaModItems.VITALITY_BOOSTER);
					tabData.accept(DotaModItems.POINT_BOOSTER);
					tabData.accept(DotaModItems.ENERGY_BOOSTER);
					tabData.accept(DotaModItems.OGRE_AXE);
					tabData.accept(DotaModItems.STAFF_OF_WIZARDRY);
					tabData.accept(DotaModItems.BLADE_OF_ALACRITY);
					tabData.accept(DotaModItems.CRYSTAL_POWER);
					tabData.accept(DotaModItems.CRYSTAL_INTELLIGENCE);
					tabData.accept(DotaModItems.CRYSTAL_AGILITY);
					tabData.accept(DotaModItems.CRYSTAL_ALMIGHTY);
					tabData.accept(DotaModItems.CRYSTAL_GLORY);
				}).build());
	}
}