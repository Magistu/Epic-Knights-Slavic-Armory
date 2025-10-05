package com.magistuarmory.slavicarmory.item;

import com.magistuarmory.slavicarmory.EpicKnightsSlavicArmory;
import com.magistuarmory.slavicarmory.config.WeaponsConfig;
import com.magistuarmory.item.WeaponType;

public class AddonWeaponTypes
{
    public static final WeaponsConfig WEAPONS_CONFIG = EpicKnightsSlavicArmory.CONFIG.weapons;

    public static final WeaponType RUS_AXE = new WeaponType(WEAPONS_CONFIG.rusAxe.baseAttackDamage, WEAPONS_CONFIG.rusAxe.baseAttackSpeed, WEAPONS_CONFIG.rusAxe.bonusAttackReach, 0.02f, 2.3f, 0, WEAPONS_CONFIG.rusAxe.enabled);
    public static final WeaponType BARDICHE = new WeaponType(WEAPONS_CONFIG.bardiche.baseAttackDamage, WEAPONS_CONFIG.bardiche.baseAttackSpeed, WEAPONS_CONFIG.bardiche.bonusAttackReach, 0.05f, 3.5f, 0, WEAPONS_CONFIG.bardiche.enabled).setTwoHanded(2).setMaxBlockDamage(3.00f);
    public static final WeaponType ROGATINA = new WeaponType(WEAPONS_CONFIG.rogatina.baseAttackDamage, WEAPONS_CONFIG.rogatina.baseAttackSpeed, WEAPONS_CONFIG.rogatina.bonusAttackReach, 0.00f, 2.4f, 0, WEAPONS_CONFIG.rogatina.enabled).setTwoHanded(1).setMaxBlockDamage(5.00f);
    public static final WeaponType WINGED_ROGATINA = new WeaponType(WEAPONS_CONFIG.wingedRogatina.baseAttackDamage, WEAPONS_CONFIG.wingedRogatina.baseAttackSpeed, WEAPONS_CONFIG.wingedRogatina.bonusAttackReach, 0.00f, 2.5f, 0, WEAPONS_CONFIG.wingedRogatina.enabled).setTwoHanded(1).setMaxBlockDamage(6.00f);
    public static final WeaponType RUS_SWORD = new WeaponType(WEAPONS_CONFIG.rusSword.baseAttackDamage, WEAPONS_CONFIG.rusSword.baseAttackSpeed, WEAPONS_CONFIG.rusSword.bonusAttackReach, 0.00f, 1.1f, 0, WEAPONS_CONFIG.rusSword.enabled);
}
