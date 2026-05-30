package com.magistuarmory.slavicarmory.item.armor;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.config.ArmorConfig;
import com.magistuarmory.item.armor.ArmorType;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class AddonArmorTypes
{
	public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(EpicKnightsSlavicArmory.ID, Registries.ARMOR_MATERIAL);
	public static final ArmorConfig ARMOR_CONFIG = EpicKnightsSlavicArmory.CONFIG.armor;

	public static final ArmorType ERIKHONKA = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "erikhonka"), ResourceLocation.parse("slavicarmory:erikhonka"), 0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableErikhonka, false, "c:steel_ingots");

	public static final ArmorType GILDED_ERIKHONKA = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_erikhonka"), ResourceLocation.parse("slavicarmory:erikhonka"), 0.6f, 0.0f, new Integer[] { 150, 315, 200, 170 }, new Integer[] { 2, 0, 7, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedErikhonka, false, "c:steel_ingots");

	public static final ArmorType LATE_PHRYGIAN_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "late_phrygian_helmet"), ResourceLocation.parse("slavicarmory:late_phrygian_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableLatePhrygianHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_LATE_PHRYGIAN_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_late_phrygian_helmet"), ResourceLocation.parse("slavicarmory:late_phrygian_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedLatePhrygianHelmet, false, "c:steel_ingots");

	public static final ArmorType BYZANTINE_LAMELLAR = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "byzantine_lamellar"), ResourceLocation.parse("default"), 0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableByzantineLamellar, true, "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_LAMELLAR = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_byzantine_lamellar"), ResourceLocation.parse("default"), 0.5f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 7, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedByzantineLamellar, true, "c:steel_ingots");

	public static final ArmorType BYZANTINE_SCALE = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "byzantine_scale"), ResourceLocation.parse("default"), 0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableByzantineScale, true, "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_SCALE = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_byzantine_scale"), ResourceLocation.parse("default"), 0.3f, 0.0f, new Integer[] { 150, 325, 200, 200 }, new Integer[] { 2, 5, 6, 3 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedByzantineScale, true, "c:steel_ingots");

	public static final ArmorType VARANGIAN_GUARD_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "varangian_guard_helmet"), ResourceLocation.parse("default"), 0.2f, 0.0f, new Integer[] { 200, 270, 200, 190 }, new Integer[] { 2, 5, 6, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableVarangianGuardHelmet, false, "c:steel_ingots");

	public static final ArmorType KAFTAN = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kaftan"), ResourceLocation.parse("default"), 0.0f, 0.0f, new Integer[] { 90, 100, 140, 110 }, new Integer[] { 1, 1, 1, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableKaftan, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType YUSHMAN = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "yushman"), ResourceLocation.parse("default"), 0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableYushman, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_YUSHMAN = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_yushman"), ResourceLocation.parse("default"), 0.4f, 0.0f, new Integer[] { 0, 0, 270, 0 }, new Integer[] { 0, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableGildedYushman, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_SHATER_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_shater_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedShaterHelmet, false, "c:steel_ingots");

	public static final ArmorType SHATER_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "shater_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableShaterHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_RAIKOVEC_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_raikovec_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedRaikovecHelmet, false, "c:steel_ingots");

	public static final ArmorType RAIKOVEC_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "raikovec_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableRaikovecHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_NIKOLSKOE_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_nikolskoe_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedNikolskoeHelmet, false, "c:steel_ingots");

	public static final ArmorType NIKOLSKOE_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "nikolskoe_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.4f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableNikolskoeHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_ANDREEVSKI_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_andreevski_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedAndreevskiHelmet, false, "c:steel_ingots");

	public static final ArmorType ANDREEVSKI_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "andreevski_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableAndreevskiHelmet, false, "c:steel_ingots");

	public static final ArmorType VARANGIAN_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "varangian_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableVarangianHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_EASTERN_KETTLEHAT = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_eastern_kettlehat"), ResourceLocation.parse("slavicarmory:eastern_kettlehat"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedEasternKettlehat, false, "c:steel_ingots");

	public static final ArmorType EASTERN_KETTLEHAT = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "eastern_kettlehat"), ResourceLocation.parse("slavicarmory:eastern_kettlehat"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableEasternKettlehat, false, "c:steel_ingots");

	public static final ArmorType GILDED_GNEZDOVO_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_gnezdovo_helmet"), ResourceLocation.parse("slavicarmory:gnezdovo_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedGnezdovoHelmet, false, "c:steel_ingots");

	public static final ArmorType GNEZDOVO_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gnezdovo_helmet"), ResourceLocation.parse("slavicarmory:gnezdovo_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGnezdovoHelmet, false, "c:steel_ingots");

	public static final ArmorType OZERNOE_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "ozernoe_helmet"), ResourceLocation.parse("slavicarmory:ozernoe_helmet"), 0.35f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableOzernoeHelmet, false, "c:steel_ingots");

	public static final ArmorType GILDED_TAGANCHA_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_tagancha_helmet"), ResourceLocation.parse("slavicarmory:tagancha_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableGildedTaganchaHelmet, false, "c:steel_ingots");

	public static final ArmorType TAGANCHA_HELMET = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "tagancha_helmet"), ResourceLocation.parse("slavicarmory:tagancha_helmet"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 220 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_IRON, ARMOR_CONFIG.enableTaganchaHelmet, false, "c:steel_ingots");

	public static final ArmorType SHAPKA = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "shapka"), ResourceLocation.parse("slavicarmory:shapka"), 0.0f, 0.0f, new Integer[] { 0, 0, 0, 150 }, new Integer[] { 0, 0, 0, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableShapka, true, "c:steel_ingots");

	public static final ArmorType RUS_CHAINMAIL = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_chainmail"), ResourceLocation.parse("slavicarmory:default"), 0.0f, 0.0f, new Integer[] { 180, 235, 250, 205 }, new Integer[] { 2, 4, 5, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusChainmail, true, "c:steel_ingots");

	public static final ArmorType BULGAR = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "bulgar"), ResourceLocation.parse("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 0, 0, 0, 240 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableBulgar, false, "c:steel_ingots");

	public static final ArmorType BAHTERETZ = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "bahteretz"), ResourceLocation.parse("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableBahteretz, true, "c:steel_ingots");

	public static final ArmorType GILDED_BAHTERETZ = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_bahteretz"), ResourceLocation.parse("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 0, 0, 250, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedBahteretz, true, "c:steel_ingots");

	public static final ArmorType KUYAK = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kuyak"), ResourceLocation.parse("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 0, 0, 200, 0 }, new Integer[] { 0, 0, 5, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableKuyak, true, "c:steel_ingots");

	public static final ArmorType KUYAK_BREASTPLATE = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kuyak_breastplate"), ResourceLocation.parse("slavicarmory:default"), 0.0f, 0.0f, new Integer[] { 0, 0, 150, 0 }, new Integer[] { 0, 0, 4, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableKuyakBreastplate, true, "c:steel_ingots");

	public static final ArmorType LAMELLAR_MAIL = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "lamellar_mail"), ResourceLocation.parse("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableLamellarMail, true, "c:steel_ingots");

	public static final ArmorType GILDED_LAMELLAR_MAIL = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_lamellar_mail"), ResourceLocation.parse("slavicarmory:default"), 0.2f, 0.0f, new Integer[] { 200, 0, 220, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedLamellarMail, true, "c:steel_ingots");

	public static final ArmorType RUS_SCALE = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_scale"), ResourceLocation.parse("slavicarmory:default"), 0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusScale, false, "c:steel_ingots");

	public static final ArmorType GILDED_RUS_SCALE = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_rus_scale"), ResourceLocation.parse("slavicarmory:default"), 0.4f, 0.2f, new Integer[] { 210, 0, 260, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedRusScale, false, "c:steel_ingots");

	public static final ArmorType RUS_HEAVY_LAMELLAR = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_heavy_lamellar"), ResourceLocation.parse("slavicarmory:default"), 0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableRusHeavyLamellar, true, "c:steel_ingots");

	public static final ArmorType GILDED_RUS_HEAVY_LAMELLAR = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_rus_heavy_lamellar"), ResourceLocation.parse("slavicarmory:default"), 0.4f, 0.0f, new Integer[] { 200, 0, 250, 0 }, new Integer[] { 2, 0, 6, 0 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, ARMOR_CONFIG.enableGildedRusHeavyLamellar, true, "c:steel_ingots");

	public static final ArmorType RUS_GAMBESON = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_gambeson"), ResourceLocation.parse("slavicarmory:default"), 0.3f, 0.0f, new Integer[] { 100, 100, 128, 88 }, new Integer[] { 1, 1, 3, 1 }, 9, SoundEvents.ARMOR_EQUIP_LEATHER, ARMOR_CONFIG.enableRusGambeson, true, "c:steel_ingots");
	
	public static final ArmorType RUS_CHAINMAIL_HOOD = new ArmorType(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath(EpicKnightsSlavicArmory.ID, "rus_chainmail_hood"), ResourceLocation.parse("default"), 0.0f, 0.0f, new Integer[] { 0, 0, 0, 205 }, new Integer[] { 0, 0, 0, 2 }, 9, SoundEvents.ARMOR_EQUIP_CHAIN, true, true, "c:steel_ingots");

	public static void init() {
		ARMOR_MATERIALS.register();
	}
}
