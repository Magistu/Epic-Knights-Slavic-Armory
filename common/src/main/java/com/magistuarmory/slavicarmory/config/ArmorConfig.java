package com.magistuarmory.slavicarmory.config;

import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.ConfigData;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

import java.util.LinkedHashMap;
import java.util.Map;

@Config(name = "armor")
public class ArmorConfig implements ConfigData
{
	@ConfigEntry.Gui.CollapsibleObject
	public Map<String, ArmorTypeConfig> armor = new LinkedHashMap<>() {{
		put("erikhonka", ArmorTypeConfig.of(0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, true));
		put("gildedErikhonka", ArmorTypeConfig.of(0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, true));
		put("latePhrygianHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedLatePhrygianHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("byzantineLamellar", ArmorTypeConfig.of(0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, true));
		put("gildedByzantineLamellar", ArmorTypeConfig.of(0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, true));
		put("byzantineScale", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, true));
		put("gildedByzantineScale", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, true));
		put("varangianGuardHelmet", ArmorTypeConfig.of(0.2f, 0.0f, new Integer[] { 200, 270, 200, 190 }, new Integer[] { 2, 5, 6, 2 }, 9, true));
		put("kaftan", ArmorTypeConfig.of(0.0f, 0.0f, new Integer[] { 90, 100, 140, 110 }, new Integer[] { 1, 1, 1, 1 }, 9, true));
		put("yushman", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, true));
		put("gildedYushman", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, true));
		put("gildedShaterHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("shaterHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedRaikovecHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("raikovecHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedNikolskoeHelmet", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("nikolskoeHelmet", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedAndreevskiHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("andreevskiHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("varangianHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedEasternKettlehat", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("easternKettlehat", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedGnezdovoHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gnezdovoHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("ozernoeHelmet", ArmorTypeConfig.of(0.35f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("gildedTaganchaHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("taganchaHelmet", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("shapka", ArmorTypeConfig.of(0.0f, 0.0f, new Integer[] { 0, 0, 0, 150 }, new Integer[] { 0, 0, 0, 1 }, 9, true));
		put("rusChainmail", ArmorTypeConfig.of(0.0f, 0.0f, new Integer[] { 180, 235, 250, 205 }, new Integer[] { 2, 4, 5, 2 }, 9, true));
		put("bulgar", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
		put("bahteretz", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("gildedBahteretz", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 0, 0, 250, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, true));
		put("kuyak", ArmorTypeConfig.of(0.2f, 0.0f, new Integer[] { 0, 0, 200, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, true));
		put("kuyakBreastplate", ArmorTypeConfig.of(0.0f, 0.0f, new Integer[] { 0, 0, 150, 0 }, new Integer[] { 0, 0, 4, 0 }, 9, true));
		put("lamellarMail", ArmorTypeConfig.of(0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("gildedLamellarMail", ArmorTypeConfig.of(0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("rusScale", ArmorTypeConfig.of(0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("gildedRusScale", ArmorTypeConfig.of(0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("rusHeavyLamellar", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("gildedRusHeavyLamellar", ArmorTypeConfig.of(0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, true));
		put("rusGambeson", ArmorTypeConfig.of(0.3f, 0.0f, new Integer[] { 100, 100, 128, 88 }, new Integer[] { 1, 1, 3, 1 }, 9, true));
		put("rusChainmailHood", ArmorTypeConfig.of(0.0f, 0.0f, new Integer[] { 0, 0, 0, 205 }, new Integer[] { 0, 0, 0, 2 }, 9, true));
	}};

	public ArmorTypeConfig get(String name) {
		return this.armor.get(name);
	}

	public static class ArmorTypeConfig {
		@ConfigEntry.Gui.RequiresRestart
		public float toughness;
		@ConfigEntry.Gui.RequiresRestart
		public float knockbackResistance;
		@ConfigEntry.Gui.RequiresRestart
		public int bootsDurability;
		@ConfigEntry.Gui.RequiresRestart
		public int leggingsDurability;
		@ConfigEntry.Gui.RequiresRestart
		public int chestplateDurability;
		@ConfigEntry.Gui.RequiresRestart
		public int helmetDurability;
		@ConfigEntry.Gui.RequiresRestart
		public int bootsDefense;
		@ConfigEntry.Gui.RequiresRestart
		public int leggingsDefense;
		@ConfigEntry.Gui.RequiresRestart
		public int chestplateDefense;
		@ConfigEntry.Gui.RequiresRestart
		public int helmetDefense;
		@ConfigEntry.Gui.RequiresRestart
		public int enchantmentValue;
		@ConfigEntry.Gui.RequiresRestart
		public boolean enabled;

		private ArmorTypeConfig() {}

		public static ArmorTypeConfig of(
				float toughness,
				float knockbackResistance,
				Integer[] durability,
				Integer[] defenseForSlot,
				int enchantmentValue,
				boolean enabled) {
			ArmorTypeConfig cfg = new ArmorTypeConfig();
			cfg.toughness = toughness;
			cfg.knockbackResistance = knockbackResistance;
			cfg.bootsDurability = durability[0];
			cfg.leggingsDurability = durability[1];
			cfg.chestplateDurability = durability[2];
			cfg.helmetDurability = durability[3];
			cfg.bootsDefense = defenseForSlot[0];
			cfg.leggingsDefense = defenseForSlot[1];
			cfg.chestplateDefense = defenseForSlot[2];
			cfg.helmetDefense = defenseForSlot[3];
			cfg.enchantmentValue = enchantmentValue;
			cfg.enabled = enabled;
			return cfg;
		}

		public static ArmorTypeConfig of(
				ArmorMaterial material,
				Integer[] durability,
				boolean enabled) {

			return of(
					material.toughness(),
					material.knockbackResistance(),
					durability,
					new Integer[]{
							material.getDefense(ArmorItem.Type.BOOTS),
							material.getDefense(ArmorItem.Type.LEGGINGS),
							material.getDefense(ArmorItem.Type.CHESTPLATE),
							material.getDefense(ArmorItem.Type.HELMET)
					},
					material.enchantmentValue(),
					enabled
			);
		}
	}
}