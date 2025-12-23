package me.daniel.passiveplayers;

import org.bukkit.plugin.java.JavaPlugin;

public class PassivePlayers extends JavaPlugin {

    private static PassivePlayers instance;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        getServer().getPluginManager().registerEvents(new DamageListener(this), this);
        getLogger().info("PassivePlayers activado con config.yml.");
    }

    public static PassivePlayers getInstance() {
        return instance;
    }
}
