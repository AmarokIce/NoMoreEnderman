package club.someoneice.nomoreenderman;

import org.bukkit.World;
import org.bukkit.entity.Enderman;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {
  @Override
  public void onEnable() {
    this.getServer().getPluginManager().registerEvents(this, this);
  }

  @EventHandler
  public void onEntitySpawn(final EntitySpawnEvent event) {
    final var entity = event.getEntity();
    if (!(entity instanceof Enderman)) {
      return;
    }

    if (entity.getWorld().getEnvironment() != World.Environment.NORMAL) {
      return;
    }

    event.setCancelled(true);
  }
}