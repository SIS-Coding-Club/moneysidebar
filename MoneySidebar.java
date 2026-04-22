package com.example.moneysidebar;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class MoneySidebar extends JavaPlugin {

    private static Economy econ = null;

    @Override
    public void onEnable() {
        // Check if Vault is installed and setup the economy
        if (!setupEconomy()) {
            getLogger().severe("Disabled because Vault or an Economy plugin wasn't found!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        // Register our scoreboard listener
        getServer().getPluginManager().registerEvents(new ScoreboardListener(this), this);
        getLogger().info("MoneySidebar has been enabled!");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

    public static Economy getEconomy() {
        return econ;
    }
}
