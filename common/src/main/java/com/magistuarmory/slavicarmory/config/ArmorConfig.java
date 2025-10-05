package com.magistuarmory.slavicarmory.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = "armors")
public class ArmorConfig implements ConfigData
{
	@ConfigEntry.Gui.RequiresRestart
	public boolean enableErikhonka;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedErikhonka;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableLatePhrygianHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedLatePhrygianHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableByzantineLamellar;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedByzantineLamellar;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableByzantineScale;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedByzantineScale;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableVarangianGuardHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableKaftan;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableYushman;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedYushman;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedShaterHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableShaterHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedRaikovecHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableRaikovecHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedNikolskoeHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableNikolskoeHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedAndreevskiHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableAndreevskiHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableVarangianHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedEasternKettlehat;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableEasternKettlehat;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedGnezdovoHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGnezdovoHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableOzernoeHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedTaganchaHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableTaganchaHelmet;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableShapka;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableRusChainmail;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableBulgar;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableBahteretz;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedBahteretz;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableKuyak;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableKuyakBreastplate;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableLamellarMail;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedLamellarMail;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableRusScale;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedRusScale;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableRusHeavyLamellar;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableGildedRusHeavyLamellar;

	@ConfigEntry.Gui.RequiresRestart
	public boolean enableRusGambeson;


	public ArmorConfig() {
		this.enableErikhonka = true;
		this.enableGildedErikhonka = true;
		this.enableLatePhrygianHelmet = true;
		this.enableGildedLatePhrygianHelmet = true;
		this.enableByzantineLamellar = true;
		this.enableGildedByzantineLamellar = true;
		this.enableByzantineScale = true;
		this.enableGildedByzantineScale = true;
		this.enableVarangianGuardHelmet = true;
		this.enableKaftan = true;
		this.enableYushman = true;
		this.enableGildedYushman = true;
		this.enableGildedShaterHelmet = true;
		this.enableShaterHelmet = true;
		this.enableGildedRaikovecHelmet = true;
		this.enableRaikovecHelmet = true;
		this.enableGildedNikolskoeHelmet = true;
		this.enableNikolskoeHelmet = true;
		this.enableGildedAndreevskiHelmet = true;
		this.enableAndreevskiHelmet = true;
		this.enableVarangianHelmet = true;
		this.enableGildedEasternKettlehat = true;
		this.enableEasternKettlehat = true;
		this.enableGildedGnezdovoHelmet = true;
		this.enableGnezdovoHelmet = true;
		this.enableOzernoeHelmet = true;
		this.enableGildedTaganchaHelmet = true;
		this.enableTaganchaHelmet = true;
		this.enableShapka = true;
		this.enableRusChainmail = true;
		this.enableBulgar = true;
		this.enableBahteretz = true;
		this.enableGildedBahteretz = true;
		this.enableKuyak = true;
		this.enableKuyakBreastplate = true;
		this.enableLamellarMail = true;
		this.enableGildedLamellarMail = true;
		this.enableRusScale = true;
		this.enableGildedRusScale = true;
		this.enableRusHeavyLamellar = true;
		this.enableGildedRusHeavyLamellar = true;
		this.enableRusGambeson = true;
	}

}
