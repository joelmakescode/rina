package de.jmc.rina.engines.player.item;

import de.jmc.rina.engines.Engine;
import org.bukkit.plugin.java.JavaPlugin;

public class ItemInteractionEngine implements Engine {
    private final JavaPlugin javaPlugin;

    public ItemInteractionEngine(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    @Override
    public void registerListener() {
        javaPlugin.getServer().getPluginManager().registerEvents(new ItemInteractionListener(), this.javaPlugin);
    }
}
