/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import java.util.function.Function;

import com.f2d.dota.item.*;
import com.f2d.dota.DotaMod;

public class DotaModItems {
	public static Item BATTLE_FURY;
	public static Item BUTTERFLY;
	public static Item DESOLATOR;
	public static Item DIVINE_RAPIER;
	public static Item SATANIC;
	public static Item ABYSSAL_BLADE;
	public static Item ECHO_SABRE;
	public static Item FALCONE_BLADE;
	public static Item WITCH_BLADE;
	public static Item CRYSTALYS;
	public static Item MONKEY_KING_BAR;
	public static Item SILVER_EDGE;
	public static Item DIFFUSAL_BLADE;
	public static Item HEAVENS_HALBERD;
	public static Item SHADOW_BLADE;
	public static Item PARASMA;
	public static Item CRYSTAL_AGILITY;
	public static Item CRYSTAL_ALMIGHTY;
	public static Item CRYSTAL_GLORY;
	public static Item CRYSTAL_INTELLIGENCE;
	public static Item CRYSTAL_POWER;
	public static Item DEEPSLATE_CRYSTAL_AGILITYA;
	public static Item DEEPSLATE_CRYSTAL_ALMIGHTY;
	public static Item DEEPSLATE_CRYSTAL_GLORY;
	public static Item DEEPSLATE_CRYSTAL_INTELLIGENCE;
	public static Item DEEPSLATE_CRYSTAL_POWER;
	public static Item DEMON_EDGE;
	public static Item JAVELIN;
	public static Item BROADSWORD;
	public static Item CLAYMORE;
	public static Item QUELLING_AXE;
	public static Item BLADES_ATTACK;
	public static Item SACRED_RELIC;
	public static Item MITHRIL_HAMMER;
	public static Item SKULL_BASHER;
	public static Item QUARTERSTAFF;
	public static Item SKYPIERCER;
	public static Item BLITZ_KNUCKLES;
	public static Item TALISMAN_OF_EVASION;
	public static Item OBLIVION_STAFF;
	public static Item ORCHID_MALEVOLENCE;
	public static Item BLOODTHORN;
	public static Item RADIANCE;
	public static Item FORCE_STAFF;
	public static Item BLADE_OF_ALACRITY;
	public static Item STAFF_OF_WIZARDRY;
	public static Item OGRE_AXE;
	public static Item ROD_OF_ATOS;
	public static Item EULS_SCEPTER;
	public static Item DISPERSER;
	public static Item CHAINMAILDOTA_CHESTPLATE;
	public static Item SPLINTMAIL_CHESTPLATE;
	public static Item BLADE_MAIL_CHESTPLATE;
	public static Item ASSAULT_CUIRASS_CHESTPLATE;
	public static Item PLATEMAIL_CHESTPLATE;
	public static Item AGHANIMS_SCEPTER;
	public static Item VITALITY_BOOSTER;
	public static Item POINT_BOOSTER;
	public static Item ENERGY_BOOSTER;
	public static Item DRAGON_LANCE;
	public static Item DAEDALUS;
	public static Item TANGO;
	public static Item HARPOON;
	public static Item TOWN_PORTAL_SCROLL;
	public static Item CRYSTAL_AGILITY_BLOCK;
	public static Item CRYSTAL_INTELLIGENCE_BLOCK;
	public static Item CRYSTAL_POWER_BLOCK;
	public static Item BLINK_DAGGER;
	public static Item ENCHANTED_MANGO;
	public static Item HEALING_SALVE;

	public static void load() {
		BATTLE_FURY = register("battle_fury", BattleFuryItem::new);
		BUTTERFLY = register("butterfly", ButterflyItem::new);
		DESOLATOR = register("desolator", DesolatorItem::new);
		DIVINE_RAPIER = register("divine_rapier", DivineRapierItem::new);
		SATANIC = register("satanic", SatanicItem::new);
		ABYSSAL_BLADE = register("abyssal_blade", AbyssalBladeItem::new);
		ECHO_SABRE = register("echo_sabre", EchoSabreItem::new);
		FALCONE_BLADE = register("falcone_blade", FalconeBladeItem::new);
		WITCH_BLADE = register("witch_blade", WitchBladeItem::new);
		CRYSTALYS = register("crystalys", CrystalysItem::new);
		MONKEY_KING_BAR = register("monkey_king_bar", MonkeyKingBarItem::new);
		SILVER_EDGE = register("silver_edge", SilverEdgeItem::new);
		DIFFUSAL_BLADE = register("diffusal_blade", DiffusalBladeItem::new);
		HEAVENS_HALBERD = register("heavens_halberd", HeavensHalberdItem::new);
		SHADOW_BLADE = register("shadow_blade", ShadowBladeItem::new);
		PARASMA = register("parasma", ParasmaItem::new);
		CRYSTAL_AGILITY = register("crystal_agility", CrystalAgilityItem::new);
		CRYSTAL_ALMIGHTY = register("crystal_almighty", CrystalAlmightyItem::new);
		CRYSTAL_GLORY = register("crystal_glory", CrystalGloryItem::new);
		CRYSTAL_INTELLIGENCE = register("crystal_intelligence", CrystalIntelligenceItem::new);
		CRYSTAL_POWER = register("crystal_power", CrystalPowerItem::new);
		DEEPSLATE_CRYSTAL_AGILITYA = block(DotaModBlocks.DEEPSLATE_CRYSTAL_AGILITYA, "deepslate_crystal_agilitya", new Item.Properties().rarity(Rarity.RARE));
		DEEPSLATE_CRYSTAL_ALMIGHTY = block(DotaModBlocks.DEEPSLATE_CRYSTAL_ALMIGHTY, "deepslate_crystal_almighty", new Item.Properties().rarity(Rarity.EPIC));
		DEEPSLATE_CRYSTAL_GLORY = block(DotaModBlocks.DEEPSLATE_CRYSTAL_GLORY, "deepslate_crystal_glory", new Item.Properties().rarity(Rarity.RARE));
		DEEPSLATE_CRYSTAL_INTELLIGENCE = block(DotaModBlocks.DEEPSLATE_CRYSTAL_INTELLIGENCE, "deepslate_crystal_intelligence", new Item.Properties().rarity(Rarity.RARE));
		DEEPSLATE_CRYSTAL_POWER = block(DotaModBlocks.DEEPSLATE_CRYSTAL_POWER, "deepslate_crystal_power", new Item.Properties().rarity(Rarity.RARE));
		DEMON_EDGE = register("demon_edge", DemonEdgeItem::new);
		JAVELIN = register("javelin", JavelinItem::new);
		BROADSWORD = register("broadsword", BroadswordItem::new);
		CLAYMORE = register("claymore", ClaymoreItem::new);
		QUELLING_AXE = register("quelling_axe", QuellingAxeItem::new);
		BLADES_ATTACK = register("blades_attack", BladesAttackItem::new);
		SACRED_RELIC = register("sacred_relic", SacredRelicItem::new);
		MITHRIL_HAMMER = register("mithril_hammer", MithrilHammerItem::new);
		SKULL_BASHER = register("skull_basher", SkullBasherItem::new);
		QUARTERSTAFF = register("quarterstaff", QuarterstaffItem::new);
		SKYPIERCER = register("skypiercer", SkypiercerItem::new);
		BLITZ_KNUCKLES = register("blitz_knuckles", BlitzKnucklesItem::new);
		TALISMAN_OF_EVASION = register("talisman_of_evasion", TalismanOfEvasionItem::new);
		OBLIVION_STAFF = register("oblivion_staff", OblivionStaffItem::new);
		ORCHID_MALEVOLENCE = register("orchid_malevolence", OrchidMalevolenceItem::new);
		BLOODTHORN = register("bloodthorn", BloodthornItem::new);
		RADIANCE = register("radiance", RadianceItem::new);
		FORCE_STAFF = register("force_staff", ForceStaffItem::new);
		BLADE_OF_ALACRITY = register("blade_of_alacrity", BladeOfAlacrityItem::new);
		STAFF_OF_WIZARDRY = register("staff_of_wizardry", StaffOfWizardryItem::new);
		OGRE_AXE = register("ogre_axe", OgreAxeItem::new);
		ROD_OF_ATOS = register("rod_of_atos", RodOfAtosItem::new);
		EULS_SCEPTER = register("euls_scepter", EulsScepterItem::new);
		DISPERSER = register("disperser", DisperserItem::new);
		CHAINMAILDOTA_CHESTPLATE = register("chainmaildota_chestplate", ChainmaildotaItem.Chestplate::new);
		SPLINTMAIL_CHESTPLATE = register("splintmail_chestplate", SplintmailItem.Chestplate::new);
		BLADE_MAIL_CHESTPLATE = register("blade_mail_chestplate", BladeMailItem.Chestplate::new);
		ASSAULT_CUIRASS_CHESTPLATE = register("assault_cuirass_chestplate", AssaultCuirassItem.Chestplate::new);
		PLATEMAIL_CHESTPLATE = register("platemail_chestplate", PlatemailItem.Chestplate::new);
		AGHANIMS_SCEPTER = register("aghanims_scepter", AghanimsScepterItem::new);
		VITALITY_BOOSTER = register("vitality_booster", VitalityBoosterItem::new);
		POINT_BOOSTER = register("point_booster", PointBoosterItem::new);
		ENERGY_BOOSTER = register("energy_booster", EnergyBoosterItem::new);
		DRAGON_LANCE = register("dragon_lance", DragonLanceItem::new);
		DAEDALUS = register("daedalus", DaedalusItem::new);
		TANGO = register("tango", TangoItem::new);
		HARPOON = register("harpoon", HarpoonItem::new);
		TOWN_PORTAL_SCROLL = register("town_portal_scroll", TownPortalScrollItem::new);
		CRYSTAL_AGILITY_BLOCK = block(DotaModBlocks.CRYSTAL_AGILITY_BLOCK, "crystal_agility_block");
		CRYSTAL_INTELLIGENCE_BLOCK = block(DotaModBlocks.CRYSTAL_INTELLIGENCE_BLOCK, "crystal_intelligence_block");
		CRYSTAL_POWER_BLOCK = block(DotaModBlocks.CRYSTAL_POWER_BLOCK, "crystal_power_block");
		BLINK_DAGGER = register("blink_dagger", BlinkDaggerItem::new);
		ENCHANTED_MANGO = register("enchanted_mango", EnchantedMangoItem::new);
		HEALING_SALVE = register("healing_salve", HealingSalveItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) registerItem(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DotaMod.MODID, name)), (Function<Item.Properties, Item>) supplier, new Item.Properties());
	}

	private static Item block(Block block, String name) {
		return block(block, name, new Item.Properties());
	}

	private static Item block(Block block, String name, Item.Properties properties) {
		return registerItem(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DotaMod.MODID, name)), prop -> new BlockItem(block, prop), properties);
	}

	private static Item registerItem(final ResourceKey<Item> id, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
		Item item = (Item) itemFactory.apply(properties.setId(id));
		if (item instanceof BlockItem blockItem) {
			blockItem.registerBlocks(Item.BY_BLOCK, item);
		}
		return (Item) Registry.register(BuiltInRegistries.ITEM, id, item);
	}
}