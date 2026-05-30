package com.magistuarmory.slavicarmory.item;

import com.magistuarmory.item.armor.DyeableMedievalArmorItem;
import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.item.armor.AddonArmorTypes;
import com.magistuarmory.api.item.ModItemsProvider;
import com.magistuarmory.item.*;
import com.magistuarmory.item.armor.MedievalArmorItem;
import com.magistuarmory.item.armor.WearableArmorDecorationItem;
import dev.architectury.registry.registries.RegistrySupplier;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class AddonItems extends ModItemsProvider
{
	public static AddonItems INSTANCE = new AddonItems();
	
	//Weapons
	public static final @Nullable RegistrySupplier<MedievalWeaponItem> STEEL_ROGATINA = INSTANCE.addMedievalWeaponItem("steel_rogatina", new Item.Properties(), ModItemTier.STEEL, AddonWeaponTypes.ROGATINA);
	public static final @Nullable RegistrySupplier<MedievalWeaponItem> STEEL_BARDICHE = INSTANCE.addMedievalWeaponItem("steel_bardiche", new Item.Properties(), ModItemTier.STEEL, AddonWeaponTypes.BARDICHE);
	public static final @Nullable RegistrySupplier<MedievalWeaponItem> STEEL_WINGED_ROGATINA = INSTANCE.addMedievalWeaponItem("steel_winged_rogatina", new Item.Properties(), ModItemTier.STEEL, AddonWeaponTypes.WINGED_ROGATINA);
	public static final @Nullable RegistrySupplier<MedievalWeaponItem> STEEL_RUS_SWORD = INSTANCE.addMedievalWeaponItem("steel_rus_sword", new Item.Properties(), ModItemTier.STEEL, AddonWeaponTypes.RUS_SWORD);
	public static final @Nullable RegistrySupplier<MedievalWeaponItem> STEEL_RUS_AXE = INSTANCE.addMedievalWeaponItem("steel_rus_axe", new Item.Properties(), ModItemTier.STEEL, AddonWeaponTypes.RUS_AXE);

	//Armor
	public static final @Nullable RegistrySupplier<MedievalArmorItem> ERIKHONKA = INSTANCE.addMedievalArmorItem("erikhonka", AddonArmorTypes.ERIKHONKA, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_ERIKHONKA = INSTANCE.addMedievalArmorItem("gilded_erikhonka", AddonArmorTypes.GILDED_ERIKHONKA, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<MedievalArmorItem> LATE_PHRYGIAN_HELMET = INSTANCE.addMedievalArmorItem("late_phrygian_helmet", AddonArmorTypes.LATE_PHRYGIAN_HELMET, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_LATE_PHRYGIAN_HELMET = INSTANCE.addMedievalArmorItem("gilded_late_phrygian_helmet", AddonArmorTypes.GILDED_LATE_PHRYGIAN_HELMET, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> BYZANTINE_LAMELLAR_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("byzantine_lamellar_chestplate", AddonArmorTypes.BYZANTINE_LAMELLAR, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 11546150);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_BYZANTINE_LAMELLAR_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("gilded_byzantine_lamellar_chestplate", AddonArmorTypes.GILDED_BYZANTINE_LAMELLAR, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 11546150);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> BYZANTINE_SCALE_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("byzantine_scale_chestplate", AddonArmorTypes.BYZANTINE_SCALE, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 0xFFFFFF);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_BYZANTINE_SCALE_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("gilded_byzantine_scale_chestplate", AddonArmorTypes.GILDED_BYZANTINE_SCALE, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 0xFFFFFF);

	public static final @Nullable RegistrySupplier<MedievalArmorItem> VARANGIAN_GUARD_HELMET = INSTANCE.addMedievalArmorItem("varangian_guard_helmet", AddonArmorTypes.VARANGIAN_GUARD_HELMET, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> KAFTAN = INSTANCE.addDyeableMedievalArmorItem("kaftan", AddonArmorTypes.KAFTAN, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 0xFFFFFF);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> KAFTAN_BOOTS = INSTANCE.addDyeableMedievalArmorItem("kaftan_boots", AddonArmorTypes.KAFTAN, ArmorItem.Type.BOOTS, new Item.Properties(), 0xFFFFFF);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> YUSHMAN_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("yushman_chestplate", AddonArmorTypes.YUSHMAN, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_YUSHMAN_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("gilded_yushman_chestplate", AddonArmorTypes.GILDED_YUSHMAN, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);

	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_SHATER_HELMET = INSTANCE.addMedievalArmorItem("gilded_shater_helmet", AddonArmorTypes.GILDED_SHATER_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> SHATER_HELMET = INSTANCE.addMedievalArmorItem("shater_helmet", AddonArmorTypes.SHATER_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_RAIKOVEC_HELMET = INSTANCE.addMedievalArmorItem("gilded_raikovec_helmet", AddonArmorTypes.GILDED_RAIKOVEC_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RAIKOVEC_HELMET = INSTANCE.addMedievalArmorItem("raikovec_helmet", AddonArmorTypes.RAIKOVEC_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_NIKOLSKOE_HELMET = INSTANCE.addMedievalArmorItem("gilded_nikolskoe_helmet", AddonArmorTypes.GILDED_NIKOLSKOE_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> NIKOLSKOE_HELMET = INSTANCE.addMedievalArmorItem("nikolskoe_helmet", AddonArmorTypes.NIKOLSKOE_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_ANDREEVSKI_HELMET = INSTANCE.addMedievalArmorItem("gilded_andreevski_helmet", AddonArmorTypes.GILDED_ANDREEVSKI_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> ANDREEVSKI_HELMET = INSTANCE.addMedievalArmorItem("andreevski_helmet", AddonArmorTypes.ANDREEVSKI_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> VARANGIAN_HELMET = INSTANCE.addMedievalArmorItem("varangian_helmet", AddonArmorTypes.VARANGIAN_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_EASTERN_KETTLEHAT = INSTANCE.addMedievalArmorItem("gilded_eastern_kettlehat", AddonArmorTypes.GILDED_EASTERN_KETTLEHAT, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> EASTERN_KETTLEHAT = INSTANCE.addMedievalArmorItem("eastern_kettlehat", AddonArmorTypes.EASTERN_KETTLEHAT, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_GNEZDOVO_HELMET = INSTANCE.addMedievalArmorItem("gilded_gnezdovo_helmet", AddonArmorTypes.GILDED_GNEZDOVO_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GNEZDOVO_HELMET = INSTANCE.addMedievalArmorItem("gnezdovo_helmet", AddonArmorTypes.GNEZDOVO_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> OZERNOE_HELMET = INSTANCE.addMedievalArmorItem("ozernoe_helmet", AddonArmorTypes.OZERNOE_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_TAGANCHA_HELMET = INSTANCE.addMedievalArmorItem("gilded_tagancha_helmet", AddonArmorTypes.GILDED_TAGANCHA_HELMET, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> TAGANCHA_HELMET = INSTANCE.addMedievalArmorItem("tagancha_helmet", AddonArmorTypes.TAGANCHA_HELMET, ArmorItem.Type.HELMET, new Item.Properties());

	public static final @Nullable RegistrySupplier<MedievalArmorItem> BULGAR_HELMET = INSTANCE.addMedievalArmorItem("bulgar_helmet", AddonArmorTypes.BULGAR, ArmorItem.Type.HELMET, new Item.Properties());
	
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RUS_CHAINMAIL_COIF = INSTANCE.addMedievalArmorItem("rus_chainmail_coif", AddonArmorTypes.RUS_CHAINMAIL, ArmorItem.Type.HELMET, new Item.Properties());
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> RUS_CHAINMAIL_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("rus_chainmail_chestplate", AddonArmorTypes.RUS_CHAINMAIL, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RUS_CHAINMAIL_LEGGINGS = INSTANCE.addMedievalArmorItem("rus_chainmail_leggings", AddonArmorTypes.RUS_CHAINMAIL, ArmorItem.Type.LEGGINGS, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RUS_CHAINMAIL_BOOTS = INSTANCE.addMedievalArmorItem("rus_chainmail_boots", AddonArmorTypes.RUS_CHAINMAIL, ArmorItem.Type.BOOTS, new Item.Properties());

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> BAHTERETZ = INSTANCE.addDyeableMedievalArmorItem("bahteretz_chestplate", AddonArmorTypes.BAHTERETZ, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> BAHTERETZ_BOOTS = INSTANCE.addDyeableMedievalArmorItem("bahteretz_boots", AddonArmorTypes.BAHTERETZ, ArmorItem.Type.BOOTS, new Item.Properties(), -4280691);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_BAHTERETZ = INSTANCE.addDyeableMedievalArmorItem("gilded_bahteretz_chestplate", AddonArmorTypes.GILDED_BAHTERETZ, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> KUYAK = INSTANCE.addDyeableMedievalArmorItem("kuyak_chestplate", AddonArmorTypes.KUYAK, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);

	public static final @Nullable RegistrySupplier<MedievalArmorItem> KUYAK_BREASTPLATE = INSTANCE.addMedievalArmorItem("kuyak_breastplate", AddonArmorTypes.KUYAK_BREASTPLATE, ArmorItem.Type.CHESTPLATE, new Item.Properties());

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> LAMELLAR_MAIL_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("lamellar_mail_chestplate", AddonArmorTypes.LAMELLAR_MAIL, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);
	public static final @Nullable RegistrySupplier<MedievalArmorItem> LAMELLAR_MAIL_BOOTS = INSTANCE.addMedievalArmorItem("lamellar_mail_boots", AddonArmorTypes.LAMELLAR_MAIL, ArmorItem.Type.BOOTS, new Item.Properties());
	
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_LAMELLAR_MAIL_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("gilded_lamellar_mail_chestplate", AddonArmorTypes.GILDED_LAMELLAR_MAIL, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);
	
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RUS_SCALE_CHESTPLATE = INSTANCE.addMedievalArmorItem("rus_scale_chestplate", AddonArmorTypes.RUS_SCALE, ArmorItem.Type.CHESTPLATE, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> RUS_SCALE_BOOTS = INSTANCE.addMedievalArmorItem("rus_scale_boots", AddonArmorTypes.RUS_SCALE, ArmorItem.Type.BOOTS, new Item.Properties());

	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_RUS_SCALE_CHESTPLATE = INSTANCE.addMedievalArmorItem("gilded_rus_scale_chestplate", AddonArmorTypes.GILDED_RUS_SCALE, ArmorItem.Type.CHESTPLATE, new Item.Properties());
	public static final @Nullable RegistrySupplier<MedievalArmorItem> GILDED_RUS_SCALE_BOOTS = INSTANCE.addMedievalArmorItem("gilded_rus_scale_boots", AddonArmorTypes.GILDED_RUS_SCALE, ArmorItem.Type.BOOTS, new Item.Properties());

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> RUS_HEAVY_LAMELLAR_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("rus_heavy_lamellar_chestplate", AddonArmorTypes.RUS_HEAVY_LAMELLAR, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 11546150);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> RUS_HEAVY_LAMELLAR_BOOTS = INSTANCE.addDyeableMedievalArmorItem("rus_heavy_lamellar_boots", AddonArmorTypes.RUS_HEAVY_LAMELLAR, ArmorItem.Type.BOOTS, new Item.Properties(), 11546150);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_RUS_HEAVY_LAMELLAR_CHESTPLATE = INSTANCE.addDyeableMedievalArmorItem("gilded_rus_heavy_lamellar_chestplate", AddonArmorTypes.GILDED_RUS_HEAVY_LAMELLAR, ArmorItem.Type.CHESTPLATE, new Item.Properties(), 11546150);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> GILDED_RUS_HEAVY_LAMELLAR_BOOTS = INSTANCE.addDyeableMedievalArmorItem("gilded_rus_heavy_lamellar_boots", AddonArmorTypes.GILDED_RUS_HEAVY_LAMELLAR, ArmorItem.Type.BOOTS, new Item.Properties(), 11546150);

	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> SHAPKA = INSTANCE.addDyeableMedievalArmorItem("shapka", AddonArmorTypes.SHAPKA, ArmorItem.Type.HELMET, new Item.Properties(), 8606770);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> RUS_GAMBESON = INSTANCE.addDyeableMedievalArmorItem("rus_gambeson", AddonArmorTypes.RUS_GAMBESON, ArmorItem.Type.CHESTPLATE, new Item.Properties(), -4280691);
	public static final @Nullable RegistrySupplier<DyeableMedievalArmorItem> RUS_GAMBESON_BOOTS = INSTANCE.addDyeableMedievalArmorItem("rus_gambeson_boots", AddonArmorTypes.RUS_GAMBESON, ArmorItem.Type.BOOTS, new Item.Properties(), -4280691);

	//Decorations
	public static final RegistrySupplier<DyeableArmorDecorationItem> VARANGIAN_BRA_DECORATION = INSTANCE.addDyeableArmorDecorationItem("varangian_bra_decoration", () -> new DyeableArmorDecorationItem(ResourceLocation.fromNamespaceAndPath(EpicKnightsSlavicArmory.ID, "varangian_bra"), new Item.Properties(), ArmorItem.Type.CHESTPLATE, 11546150));
	public static final RegistrySupplier<DyeableArmorDecorationItem> BELT_DECORATION = INSTANCE.addDyeableArmorDecorationItem("belt_decoration", () -> new DyeableArmorDecorationItem(ResourceLocation.fromNamespaceAndPath(EpicKnightsSlavicArmory.ID, "belt"), new Item.Properties(), ArmorItem.Type.CHESTPLATE, 11546150));
	public static final RegistrySupplier<WearableArmorDecorationItem> RUS_CHAINMAIL_HOOD_DECORATION = INSTANCE.addWearableArmorDecorationItem("rus_chainmail_hood_decoration", AddonArmorTypes.RUS_CHAINMAIL_HOOD, ArmorItem.Type.CHESTPLATE, new Item.Properties());

	public AddonItems()
	{
		super(EpicKnightsSlavicArmory.ID);
	}
}
