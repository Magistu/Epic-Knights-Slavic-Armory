package com.magistuarmory.slavicarmory.item;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.config.WeaponsConfig;
import com.magistuarmory.item.WeaponType;

public class AddonWeaponTypes
{
    public static final WeaponsConfig WEAPONS_CONFIG = EpicKnightsSlavicArmory.CONFIG.weapons;

    public static final WeaponType RUS_AXE = WEAPONS_CONFIG.getMelee("rusAxe");
    public static final WeaponType BARDICHE = WEAPONS_CONFIG.getMelee("bardiche");
    public static final WeaponType ROGATINA = WEAPONS_CONFIG.getMelee("rogatina");
    public static final WeaponType WINGED_ROGATINA = WEAPONS_CONFIG.getMelee("wingedRogatina");
    public static final WeaponType RUS_SWORD = WEAPONS_CONFIG.getMelee("rusSword");
}
