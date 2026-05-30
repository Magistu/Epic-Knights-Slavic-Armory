package com.magistuarmory.slavicarmory;

import com.magistuarmory.slavicarmory.client.render.model.AddonModels;
import com.magistuarmory.slavicarmory.config.AddonConfig;
import com.magistuarmory.slavicarmory.item.AddonItems;
import com.magistuarmory.slavicarmory.item.armor.AddonArmorTypes;
import com.magistuarmory.slavicarmory.misc.AddonCreativeTabs;
import dev.architectury.platform.Platform;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import me.shedaniel.autoconfig.serializer.PartitioningSerializer;
import net.fabricmc.api.EnvType;

public class EpicKnightsSlavicArmory
{
	public static final String ID = "slavicarmory";
	public static AddonConfig CONFIG;

	static
	{
		AutoConfig.register(AddonConfig.class, PartitioningSerializer.wrap(JanksonConfigSerializer::new));
		CONFIG = AutoConfig.getConfigHolder(AddonConfig.class).getConfig();
	}

	public static void init()
	{
		System.out.println("Hello from Epic Knights Addon init!");
		AddonItems.INSTANCE.init();
		AddonCreativeTabs.init();
		AddonArmorTypes.init();
		if (Platform.getEnv() == EnvType.CLIENT)
			AddonModels.INSTANCE.init(AddonItems.INSTANCE);
	}
}
