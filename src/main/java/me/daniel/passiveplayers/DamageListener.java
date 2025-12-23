package me.daniel.passiveplayers;

import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.List;

public class DamageListener implements Listener {

    private final PassivePlayers plugin;

    public DamageListener(PassivePlayers plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDamage(EntityDamageByEntityEvent event) {

        if (!(event.getEntity() instanceof Player victim)) return;

        String worldName = victim.getWorld().getName();
        List<String> allowedWorlds = plugin.getConfig().getStringList("allowed-worlds");

        // Si el mundo NO está en la lista, salir
        if (!allowedWorlds.contains(worldName)) return;

        // Jugador → jugador
        if (event.getDamager() instanceof Player) {
            event.setCancelled(true);
            return;
        }

        // Proyectiles de jugadores
        if (event.getDamager() instanceof Projectile projectile) {
            if (projectile.getShooter() instanceof Player) {
                event.setCancelled(true);
            }
        }
    }
}
