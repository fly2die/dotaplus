/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.f2d.dota.init;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.f2d.dota.DotaMod;

public class DotaModSounds {
	public static SoundEvent ITEM_ABYSSAL_BLADE;
	public static SoundEvent ITEM_BASHER;
	public static SoundEvent ITEM_BATTLE_FURY;
	public static SoundEvent ITEM_BUTTERFLY;
	public static SoundEvent ITEM_DESOLATOR;
	public static SoundEvent ITEM_DIFFUSAL_BLADE;
	public static SoundEvent ITEM_HEAVEN_HALBERD;
	public static SoundEvent ITEM_MKB;
	public static SoundEvent ITEM_SHADOW_BLADE;
	public static SoundEvent ITEM_SILVER_EDGE;
	public static SoundEvent ITEM_BLOODTHORN;
	public static SoundEvent ITEM_ORCHID;
	public static SoundEvent ITEM_RADIANCE;
	public static SoundEvent ITEM_FORCE_STAFF;
	public static SoundEvent ITEM_ROD_OF_ATOS;
	public static SoundEvent ITEM_EULS_SCEPTER;
	public static SoundEvent ITEM_HARPOON;
	public static SoundEvent ITEM_TOWN_PORTAL_SCROLL;
	public static SoundEvent ITEM_BLINK_DAGGER;
	public static SoundEvent ITEM_ENCHANTED_MANGO;
	public static SoundEvent ITEM_HEALING_SALVE;
	public static SoundEvent ITEM_GLIMMER_CAPE;
	public static SoundEvent ITEM_SHADOW_AMULET;

	public static void load() {
		ITEM_ABYSSAL_BLADE = register("item.abyssal_blade", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.abyssal_blade")));
		ITEM_BASHER = register("item.basher", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.basher")));
		ITEM_BATTLE_FURY = register("item.battle_fury", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.battle_fury")));
		ITEM_BUTTERFLY = register("item.butterfly", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.butterfly")));
		ITEM_DESOLATOR = register("item.desolator", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.desolator")));
		ITEM_DIFFUSAL_BLADE = register("item.diffusal_blade", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.diffusal_blade")));
		ITEM_HEAVEN_HALBERD = register("item.heaven_halberd", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.heaven_halberd")));
		ITEM_MKB = register("item.mkb", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.mkb")));
		ITEM_SHADOW_BLADE = register("item.shadow_blade", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.shadow_blade")));
		ITEM_SILVER_EDGE = register("item.silver_edge", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.silver_edge")));
		ITEM_BLOODTHORN = register("item.bloodthorn", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.bloodthorn")));
		ITEM_ORCHID = register("item.orchid", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.orchid")));
		ITEM_RADIANCE = register("item.radiance", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.radiance")));
		ITEM_FORCE_STAFF = register("item.force_staff", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.force_staff")));
		ITEM_ROD_OF_ATOS = register("item.rod_of_atos", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.rod_of_atos")));
		ITEM_EULS_SCEPTER = register("item.euls_scepter", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.euls_scepter")));
		ITEM_HARPOON = register("item.harpoon", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.harpoon")));
		ITEM_TOWN_PORTAL_SCROLL = register("item.town_portal_scroll", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.town_portal_scroll")));
		ITEM_BLINK_DAGGER = register("item.blink_dagger", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.blink_dagger")));
		ITEM_ENCHANTED_MANGO = register("item.enchanted_mango", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.enchanted_mango")));
		ITEM_HEALING_SALVE = register("item.healing_salve", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.healing_salve")));
		ITEM_GLIMMER_CAPE = register("item.glimmer_cape", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.glimmer_cape")));
		ITEM_SHADOW_AMULET = register("item.shadow_amulet", SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("dota", "item.shadow_amulet")));
	}

	private static SoundEvent register(String registryname, SoundEvent element) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, Identifier.fromNamespaceAndPath(DotaMod.MODID, registryname), element);
	}
}