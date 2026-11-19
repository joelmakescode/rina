package de.jmc.rina.feature.starteritem;

import de.jmc.rina.feature.Feature;
import org.bukkit.plugin.java.JavaPlugin;

public class StarterItemFeature implements Feature {
    private final JavaPlugin javaPlugin;
    private final StarterItemService starterItemService;

    public StarterItemFeature(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
        this.starterItemService = new StarterItemService();
    }

    @Override
    public void enable() {
        javaPlugin
                .getServer()
                .getPluginManager()
                .registerEvents(new StarterItemListener(this.starterItemService), javaPlugin);
    }
}
