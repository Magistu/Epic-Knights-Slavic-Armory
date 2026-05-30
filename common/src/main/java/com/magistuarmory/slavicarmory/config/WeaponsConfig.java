package com.magistuarmory.slavicarmory.config;

import com.magistuarmory.item.WeaponType;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

import java.util.LinkedHashMap;
import java.util.Map;

@Config(name = "weapons")
public class WeaponsConfig implements ConfigData {

    @ConfigEntry.Gui.CollapsibleObject
    private Map<String, WeaponType> meleeWeapons = new LinkedHashMap<>() {{
        put("rusAxe", WeaponType.of(4.80f, 1.05f, 0.00f, 0.02f, 2.3f, 0, true));
        put("bardiche", WeaponType.of(7.40f, 0.80f, 1.00f, 0.05f, 3.5f, 0, true, 2, 3.00f, true, false, false));
        put("rogatina", WeaponType.of(3.00f, 1.17f, 1.60f, 0.00f, 2.4f, 0, true, 1, 5.00f, true, false, false));
        put("wingedRogatina", WeaponType.of(3.10f, 1.10f, 1.60f, 0.00f, 2.5f, 0, true, 1, 6.00f, true, false, false));
        put("rusSword", WeaponType.of(3.50f, 1.60f, 0.00f, 0.00f, 1.1f, 0, true));
    }};

    public WeaponType getMelee(String name) {
        return meleeWeapons.get(name);
    }
}
