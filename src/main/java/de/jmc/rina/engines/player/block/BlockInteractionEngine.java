package de.jmc.rina.engines.player.block;

import de.jmc.rina.engines.Engine;
import org.bukkit.plugin.java.JavaPlugin;

public class BlockInteractionEngine implements Engine {
    private final JavaPlugin javaPlugin;

    public BlockInteractionEngine(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    @Override
    public void registerListener() {
        javaPlugin.getServer().getPluginManager().registerEvents(new BlockInteractionListener(), this.javaPlugin);
    }
}
