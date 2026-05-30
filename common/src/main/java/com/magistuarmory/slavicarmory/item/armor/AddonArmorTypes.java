package com.magistuarmory.slavicarmory.item.armor;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.config.ArmorConfig;
import com.magistuarmory.item.armor.ArmorType;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public class AddonArmorTypes
{
	public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(EpicKnightsSlavicArmory.ID, Registries.ARMOR_MATERIAL);
	public static final ArmorConfig ARMOR_CONFIG = EpicKnightsSlavicArmory.CONFIG.armor;

	public static final ArmorType ERIKHONKA = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "erikhonka"), ResourceLocation.parse("slavicarmory:erikhonka"), ARMOR_CONFIG.get("erikhonka"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_ERIKHONKA = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_erikhonka"), ResourceLocation.parse("slavicarmory:erikhonka"), ARMOR_CONFIG.get("gildedErikhonka"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType LATE_PHRYGIAN_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "late_phrygian_helmet"), ResourceLocation.parse("slavicarmory:late_phrygian_helmet"), ARMOR_CONFIG.get("latePhrygianHelmet"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType GILDED_LATE_PHRYGIAN_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_late_phrygian_helmet"), ResourceLocation.parse("slavicarmory:late_phrygian_helmet"), ARMOR_CONFIG.get("gildedLatePhrygianHelmet"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType BYZANTINE_LAMELLAR = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "byzantine_lamellar"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("byzantineLamellar"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_LAMELLAR = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_byzantine_lamellar"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("gildedByzantineLamellar"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType BYZANTINE_SCALE = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "byzantine_scale"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("byzantineScale"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType GILDED_BYZANTINE_SCALE = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_byzantine_scale"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("gildedByzantineScale"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType VARANGIAN_GUARD_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "varangian_guard_helmet"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("varangianGuardHelmet"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType KAFTAN = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kaftan"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("kaftan"), SoundEvents.ARMOR_EQUIP_LEATHER, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType YUSHMAN = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "yushman"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("yushman"), SoundEvents.ARMOR_EQUIP_LEATHER, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_YUSHMAN = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_yushman"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("gildedYushman"), SoundEvents.ARMOR_EQUIP_LEATHER, true, () -> Ingredient.of(TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("magistuarmory:woolen_fabric"))));

	public static final ArmorType GILDED_SHATER_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_shater_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("gildedShaterHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType SHATER_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "shater_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("shaterHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_RAIKOVEC_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_raikovec_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("gildedRaikovecHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType RAIKOVEC_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "raikovec_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("raikovecHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_NIKOLSKOE_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_nikolskoe_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("gildedNikolskoeHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType NIKOLSKOE_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "nikolskoe_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("nikolskoeHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_ANDREEVSKI_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_andreevski_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("gildedAndreevskiHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType ANDREEVSKI_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "andreevski_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("andreevskiHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType VARANGIAN_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "varangian_helmet"), ResourceLocation.parse("slavicarmory:eastern_helmet"), ARMOR_CONFIG.get("varangianHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_EASTERN_KETTLEHAT = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_eastern_kettlehat"), ResourceLocation.parse("slavicarmory:eastern_kettlehat"), ARMOR_CONFIG.get("gildedEasternKettlehat"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType EASTERN_KETTLEHAT = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "eastern_kettlehat"), ResourceLocation.parse("slavicarmory:eastern_kettlehat"), ARMOR_CONFIG.get("easternKettlehat"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_GNEZDOVO_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_gnezdovo_helmet"), ResourceLocation.parse("slavicarmory:gnezdovo_helmet"), ARMOR_CONFIG.get("gildedGnezdovoHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GNEZDOVO_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gnezdovo_helmet"), ResourceLocation.parse("slavicarmory:gnezdovo_helmet"), ARMOR_CONFIG.get("gnezdovoHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType OZERNOE_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "ozernoe_helmet"), ResourceLocation.parse("slavicarmory:ozernoe_helmet"), ARMOR_CONFIG.get("ozernoeHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType GILDED_TAGANCHA_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_tagancha_helmet"), ResourceLocation.parse("slavicarmory:tagancha_helmet"), ARMOR_CONFIG.get("gildedTaganchaHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType TAGANCHA_HELMET = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "tagancha_helmet"), ResourceLocation.parse("slavicarmory:tagancha_helmet"), ARMOR_CONFIG.get("taganchaHelmet"), SoundEvents.ARMOR_EQUIP_IRON, false, "c:steel_ingots");

	public static final ArmorType SHAPKA = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "shapka"), ResourceLocation.parse("slavicarmory:shapka"), ARMOR_CONFIG.get("shapka"), SoundEvents.ARMOR_EQUIP_LEATHER, true, "c:steel_ingots");

	public static final ArmorType RUS_CHAINMAIL = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_chainmail"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("rusChainmail"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType BULGAR = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "bulgar"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("bulgar"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType BAHTERETZ = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "bahteretz"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("bahteretz"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType GILDED_BAHTERETZ = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_bahteretz"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("gildedBahteretz"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType KUYAK = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kuyak"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("kuyak"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType KUYAK_BREASTPLATE = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "kuyak_breastplate"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("kuyakBreastplate"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType LAMELLAR_MAIL = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "lamellar_mail"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("lamellarMail"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType GILDED_LAMELLAR_MAIL = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_lamellar_mail"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("gildedLamellarMail"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType RUS_SCALE = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_scale"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("rusScale"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType GILDED_RUS_SCALE = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_rus_scale"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("gildedRusScale"), SoundEvents.ARMOR_EQUIP_CHAIN, false, "c:steel_ingots");

	public static final ArmorType RUS_HEAVY_LAMELLAR = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_heavy_lamellar"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("rusHeavyLamellar"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType GILDED_RUS_HEAVY_LAMELLAR = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "gilded_rus_heavy_lamellar"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("gildedRusHeavyLamellar"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	public static final ArmorType RUS_GAMBESON = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath("slavicarmory", "rus_gambeson"), ResourceLocation.parse("slavicarmory:default"), ARMOR_CONFIG.get("rusGambeson"), SoundEvents.ARMOR_EQUIP_LEATHER, true, "c:steel_ingots");
	
	public static final ArmorType RUS_CHAINMAIL_HOOD = create(ARMOR_MATERIALS, ResourceLocation.fromNamespaceAndPath(EpicKnightsSlavicArmory.ID, "rus_chainmail_hood"), ResourceLocation.parse("default"), ARMOR_CONFIG.get("rusChainmailHood"), SoundEvents.ARMOR_EQUIP_CHAIN, true, "c:steel_ingots");

	private static ArmorType create(DeferredRegister<ArmorMaterial> armorMaterial,
	                                ResourceLocation location,
	                                ResourceLocation modelLocation,
	                                ArmorConfig.ArmorTypeConfig config,
	                                Holder<SoundEvent> equipSound,
	                                boolean dyeable,
	                                String repairItemTag) {
		return new ArmorType(armorMaterial, location, modelLocation, config.toughness, config.knockbackResistance, new Integer[] {config.bootsDurability, config.leggingsDurability, config.chestplateDurability, config.helmetDurability}, new Integer[] {config.bootsDefense, config.leggingsDefense, config.chestplateDefense, config.helmetDefense}, config.enchantmentValue, equipSound, config.enabled, dyeable, repairItemTag);
	}

	private static ArmorType create(DeferredRegister<ArmorMaterial> armorMaterial,
	                                ResourceLocation location,
	                                ResourceLocation modelLocation,
	                                ArmorConfig.ArmorTypeConfig config,
	                                Holder<SoundEvent> equipSound,
	                                boolean dyeable,
	                                Supplier<Ingredient> ingredientSupplier) {
		return new ArmorType(armorMaterial, location, modelLocation, config.toughness, config.knockbackResistance, new Integer[] {config.bootsDurability, config.leggingsDurability, config.chestplateDurability, config.helmetDurability}, new Integer[] {config.bootsDefense, config.leggingsDefense, config.chestplateDefense, config.helmetDefense}, config.enchantmentValue, equipSound, config.enabled, dyeable, ingredientSupplier);
	}

	private static ArmorType create(DeferredRegister<ArmorMaterial> armorMaterial,
	                                ResourceLocation location,
	                                ResourceLocation modelLocation,
	                                ArmorConfig.ArmorTypeConfig config,
	                                Holder<SoundEvent> equipSound,
	                                boolean dyeable) {
		return new ArmorType(armorMaterial, location, modelLocation, config.toughness, config.knockbackResistance, new Integer[] {config.bootsDurability, config.leggingsDurability, config.chestplateDurability, config.helmetDurability}, new Integer[] {config.bootsDefense, config.leggingsDefense, config.chestplateDefense, config.helmetDefense}, config.enchantmentValue, equipSound, dyeable, config.enabled);
	}

	public static void init() {
		ARMOR_MATERIALS.register();
	}
}
