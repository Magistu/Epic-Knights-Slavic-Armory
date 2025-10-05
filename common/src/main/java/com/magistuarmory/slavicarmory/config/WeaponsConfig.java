package com.magistuarmory.slavicarmory.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = "weapons")
public class WeaponsConfig implements ConfigData
{
    @ConfigEntry.Gui.CollapsibleObject
    public RusAxeConfig rusAxe;
    @ConfigEntry.Gui.CollapsibleObject
    public BardicheConfig bardiche;
    @ConfigEntry.Gui.CollapsibleObject
    public RogatinaConfig rogatina;
    @ConfigEntry.Gui.CollapsibleObject
    public WingedRogatinaConfig wingedRogatina;
    @ConfigEntry.Gui.CollapsibleObject
    public RusSwordConfig rusSword;

    public WeaponsConfig() {
        this.rusAxe = new RusAxeConfig();
        this.bardiche = new BardicheConfig();
        this.rogatina = new RogatinaConfig();
        this.wingedRogatina = new WingedRogatinaConfig();
        this.rusSword = new RusSwordConfig();
    }

    public static class RusAxeConfig
    {
        @ConfigEntry.Gui.RequiresRestart
        public boolean enabled;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackDamage;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackSpeed;
        @ConfigEntry.Gui.RequiresRestart
        public float bonusAttackReach;

        public RusAxeConfig() {
            this.enabled = true;
            this.baseAttackDamage = 4.80f;
            this.baseAttackSpeed = 1.05f;
            this.bonusAttackReach = 0.00f;
        }
    }
    public static class BardicheConfig
    {
        @ConfigEntry.Gui.RequiresRestart
        public boolean enabled;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackDamage;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackSpeed;
        @ConfigEntry.Gui.RequiresRestart
        public float bonusAttackReach;

        public BardicheConfig() {
            this.enabled = true;
            this.baseAttackDamage = 7.40f;
            this.baseAttackSpeed = 0.80f;
            this.bonusAttackReach = 1.00f;
        }
    }
    public static class RogatinaConfig
    {
        @ConfigEntry.Gui.RequiresRestart
        public boolean enabled;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackDamage;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackSpeed;
        @ConfigEntry.Gui.RequiresRestart
        public float bonusAttackReach;

        public RogatinaConfig() {
            this.enabled = true;
            this.baseAttackDamage = 3.00f;
            this.baseAttackSpeed = 1.17f;
            this.bonusAttackReach = 1.60f;
        }
    }
    public static class WingedRogatinaConfig
    {
        @ConfigEntry.Gui.RequiresRestart
        public boolean enabled;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackDamage;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackSpeed;
        @ConfigEntry.Gui.RequiresRestart
        public float bonusAttackReach;

        public WingedRogatinaConfig() {
            this.enabled = true;
            this.baseAttackDamage = 3.10f;
            this.baseAttackSpeed = 1.10f;
            this.bonusAttackReach = 1.60f;
        }
    }
    public static class RusSwordConfig
    {
        @ConfigEntry.Gui.RequiresRestart
        public boolean enabled;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackDamage;
        @ConfigEntry.Gui.RequiresRestart
        public float baseAttackSpeed;
        @ConfigEntry.Gui.RequiresRestart
        public float bonusAttackReach;

        public RusSwordConfig() {
            this.enabled = true;
            this.baseAttackDamage = 3.50f;
            this.baseAttackSpeed = 1.60f;
            this.bonusAttackReach = 0.00f;
        }
    }
}
