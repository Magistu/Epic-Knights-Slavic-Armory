package com.magistuarmory.slavicarmory.forge;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EpicKnightsSlavicArmory.ID)
public class EpicKnightsSlavicArmoryForge
{
    public EpicKnightsSlavicArmoryForge()
    {
        System.out.println("zaebok");
        EventBuses.registerModEventBus(EpicKnightsSlavicArmory.ID, FMLJavaModLoadingContext.get().getModEventBus());

        MinecraftForge.EVENT_BUS.register(this);

        EpicKnightsSlavicArmory.init();
    }
}
