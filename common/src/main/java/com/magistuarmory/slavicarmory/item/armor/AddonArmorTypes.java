package com.magistuarmory.slavicarmory.item.armor;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.config.ArmorConfig;
import com.magistuarmory.item.armor.ArmorType;
import dev.architectury.platform.Platform;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.crafting.Ingredient;

public class AddonArmorTypes
{
	public static final ArmorConfig ARMOR_CONFIG = EpicKnightsSlavicArmory.CONFIG.armor;

	public static final ArmorType ERIKHONKA = new ArmorType(new ResourceLocation("slavicarmory", "erikhonka"), new ResourceLocation("slavicarmory:erikhonka"), 0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableErikhonka, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_ERIKHONKA = new ArmorType(new ResourceLocation("slavicarmory", "gilded_erikhonka"), new ResourceLocation("slavicarmory:erikhonka"), 0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedErikhonka, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType LATE_PHRYGIAN_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "late_phrygian_helmet"), new ResourceLocation("slavicarmory:late_phrygian_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableLatePhrygianHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_LATE_PHRYGIAN_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_late_phrygian_helmet"), new ResourceLocation("slavicarmory:late_phrygian_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedLatePhrygianHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType BYZANTINE_LAMELLAR = new ArmorType(new ResourceLocation("slavicarmory", "byzantine_lamellar"), new ResourceLocation("default"), 0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableByzantineLamellar, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_LAMELLAR = new ArmorType(new ResourceLocation("slavicarmory", "gilded_byzantine_lamellar"), new ResourceLocation("default"), 0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedByzantineLamellar, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType BYZANTINE_SCALE = new ArmorType(new ResourceLocation("slavicarmory", "byzantine_scale"), new ResourceLocation("default"), 0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableByzantineScale, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_SCALE = new ArmorType(new ResourceLocation("slavicarmory", "gilded_byzantine_scale"), new ResourceLocation("default"), 0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedByzantineScale, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType VARANGIAN_GUARD_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "varangian_guard_helmet"), new ResourceLocation("default"), 0.2f, 0.0f, new Integer[] { 200, 270, 200, 190 }, new Integer[] { 2, 5, 6, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableVarangianGuardHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType KAFTAN = new ArmorType(new ResourceLocation("slavicarmory", "kaftan"), new ResourceLocation("default"), 0.0f, 0.0f, new Integer[] { 90, 100, 140, 110 }, new Integer[] { 1, 1, 1, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableKaftan, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, new ResourceLocation("magistuarmory:woolen_fabric"))));

	public static final ArmorType YUSHMAN = new ArmorType(new ResourceLocation("slavicarmory", "yushman"), new ResourceLocation("default"), 0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableYushman, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, new ResourceLocation("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_YUSHMAN = new ArmorType(new ResourceLocation("slavicarmory", "gilded_yushman"), new ResourceLocation("default"), 0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableGildedYushman, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, new ResourceLocation("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_SHATER_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_shater_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedShaterHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType SHATER_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "shater_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableShaterHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_RAIKOVEC_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_raikovec_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedRaikovecHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType RAIKOVEC_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "raikovec_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableRaikovecHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_NIKOLSKOE_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_nikolskoe_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedNikolskoeHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType NIKOLSKOE_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "nikolskoe_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableNikolskoeHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_ANDREEVSKI_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_andreevski_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedAndreevskiHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType ANDREEVSKI_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "andreevski_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableAndreevskiHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType VARANGIAN_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "varangian_helmet"), new ResourceLocation("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableVarangianHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_EASTERN_KETTLEHAT = new ArmorType(new ResourceLocation("slavicarmory", "gilded_eastern_kettlehat"), new ResourceLocation("slavicarmory:eastern_kettlehat"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedEasternKettlehat, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType EASTERN_KETTLEHAT = new ArmorType(new ResourceLocation("slavicarmory", "eastern_kettlehat"), new ResourceLocation("slavicarmory:eastern_kettlehat"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableEasternKettlehat, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_GNEZDOVO_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_gnezdovo_helmet"), new ResourceLocation("slavicarmory:gnezdovo_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedGnezdovoHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GNEZDOVO_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gnezdovo_helmet"), new ResourceLocation("slavicarmory:gnezdovo_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGnezdovoHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType OZERNOE_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "ozernoe_helmet"), new ResourceLocation("slavicarmory:ozernoe_helmet"), 0.35f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableOzernoeHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_TAGANCHA_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "gilded_tagancha_helmet"), new ResourceLocation("slavicarmory:tagancha_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedTaganchaHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType TAGANCHA_HELMET = new ArmorType(new ResourceLocation("slavicarmory", "tagancha_helmet"), new ResourceLocation("slavicarmory:tagancha_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableTaganchaHelmet, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType SHAPKA = new ArmorType(new ResourceLocation("slavicarmory", "shapka"), new ResourceLocation("slavicarmory:shapka"), 0.0f, 0.0f, new Integer[] { 0, 0, 0, 150 }, new Integer[] { 0, 0, 0, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableShapka, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType RUS_CHAINMAIL = new ArmorType(new ResourceLocation("slavicarmory", "rus_chainmail"), new ResourceLocation("slavicarmory:default"), 0.0f, 0.0f, new Integer[] { 180, 235, 250, 205 }, new Integer[] { 2, 4, 5, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusChainmail, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType BULGAR = new ArmorType(new ResourceLocation("slavicarmory", "bulgar"), new ResourceLocation("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableBulgar, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType BAHTERETZ = new ArmorType(new ResourceLocation("slavicarmory", "bahteretz"), new ResourceLocation("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableBahteretz, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_BAHTERETZ = new ArmorType(new ResourceLocation("slavicarmory", "gilded_bahteretz"), new ResourceLocation("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 0, 0, 250, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedBahteretz, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType KUYAK = new ArmorType(new ResourceLocation("slavicarmory", "kuyak"), new ResourceLocation("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 0, 0, 200, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableKuyak, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType KUYAK_BREASTPLATE = new ArmorType(new ResourceLocation("slavicarmory", "kuyak_breastplate"), new ResourceLocation("slavicarmory:default"), 0.0f, 0.0f, new Integer[] { 0, 0, 150, 0 }, new Integer[] { 0, 0, 4, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableKuyakBreastplate, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType LAMELLAR_MAIL = new ArmorType(new ResourceLocation("slavicarmory", "lamellar_mail"), new ResourceLocation("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableLamellarMail, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_LAMELLAR_MAIL = new ArmorType(new ResourceLocation("slavicarmory", "gilded_lamellar_mail"), new ResourceLocation("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedLamellarMail, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType RUS_SCALE = new ArmorType(new ResourceLocation("slavicarmory", "rus_scale"), new ResourceLocation("slavicarmory:default"), 0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusScale, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_RUS_SCALE = new ArmorType(new ResourceLocation("slavicarmory", "gilded_rus_scale"), new ResourceLocation("slavicarmory:default"), 0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedRusScale, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType RUS_HEAVY_LAMELLAR = new ArmorType(new ResourceLocation("slavicarmory", "rus_heavy_lamellar"), new ResourceLocation("slavicarmory:default"), 0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusHeavyLamellar, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType GILDED_RUS_HEAVY_LAMELLAR = new ArmorType(new ResourceLocation("slavicarmory", "gilded_rus_heavy_lamellar"), new ResourceLocation("slavicarmory:default"), 0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedRusHeavyLamellar, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

	public static final ArmorType RUS_GAMBESON = new ArmorType(new ResourceLocation("slavicarmory", "rus_gambeson"), new ResourceLocation("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 100, 100, 128, 88 }, new Integer[] { 1, 1, 3, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableRusGambeson, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");
	
	public static final ArmorType RUS_CHAINMAIL_HOOD = new ArmorType(new ResourceLocation(EpicKnightsSlavicArmory.ID, "rus_chainmail_hood"), new ResourceLocation("default"), 0.0f, 0.0f, new Integer[] { 0, 0, 0, 205 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, true, Platform.isForge() ? "forge:ingots/steel" : "c:steel_ingots");

}
