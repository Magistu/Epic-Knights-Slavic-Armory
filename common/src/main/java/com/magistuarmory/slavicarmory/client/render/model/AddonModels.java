package com.magistuarmory.slavicarmory.client.render.model;

import com.magistuarmory.api.client.render.model.ModModelsProvider;
import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.client.render.model.armor.*;
import com.magistuarmory.slavicarmory.client.render.model.decoration.BeltModel;
import com.magistuarmory.slavicarmory.client.render.model.decoration.HoodModel;
import com.magistuarmory.slavicarmory.client.render.model.decoration.VarangianBraModel;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class AddonModels extends ModModelsProvider
{
	public static AddonModels INSTANCE = new AddonModels(EpicKnightsSlavicArmory.ID);

	// Armor
	public static final ModelLayerLocation ERIKHONKA_LOCATION = INSTANCE.addArmorModel("erikhonka", ErikhonkaModel::createLayer);
	public static final ModelLayerLocation LATE_PHRYGIAN_HELMET_LOCATION = INSTANCE.addArmorModel("late_phrygian_helmet", LatePhrygianHelmetModel::createLayer);
	public static final ModelLayerLocation EASTERN_HELMET_LOCATION = INSTANCE.addArmorModel("eastern_helmet", EasternHelmetModel::createLayer);
	public static final ModelLayerLocation EASTERN_KETTLEHAT_LOCATION = INSTANCE.addArmorModel("eastern_kettlehat", EasternKettlehatModel::createLayer);
	public static final ModelLayerLocation GNEZDOVO_HELMET_LOCATION = INSTANCE.addArmorModel("gnezdovo_helmet", GnezdovoHelmetModel::createLayer);
	public static final ModelLayerLocation OZERNOE_HELMET_LOCATION = INSTANCE.addArmorModel("ozernoe_helmet", OzernoeHelmetModel::createLayer);
	public static final ModelLayerLocation TAGANCHA_HELMET_LOCATION = INSTANCE.addArmorModel("tagancha_helmet", TaganchaHelmetModel::createLayer);
	public static final ModelLayerLocation SHAPKA_LOCATION = INSTANCE.addArmorModel("shapka", ShapkaModel::createLayer);

	// Decorations
	public static final ModelLayerLocation VARANGIAN_BRA_LOCATION = INSTANCE.addDecorationModel("varangian_bra", VarangianBraModel::createLayer);
	public static final ModelLayerLocation BELT_LOCATION = INSTANCE.addDecorationModel("belt", BeltModel::createLayer);
	public static final ModelLayerLocation RUS_CHAINMAIL_HOOD_LOCATION = INSTANCE.addDecorationModel("rus_chainmail_hood", HoodModel::createLayer);

	public AddonModels(String modId)
	{
		super(modId);
	}
}