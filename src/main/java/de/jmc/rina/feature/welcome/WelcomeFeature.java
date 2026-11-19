package de.jmc.rina.feature.welcome;

import de.jmc.rina.config.RinaConfig;
import de.jmc.rina.feature.Feature;
import org.bukkit.plugin.java.JavaPlugin;

public class WelcomeFeature implements Feature {
    private final JavaPlugin javaPlugin;
    private final WelcomeService welcomeService;

    public WelcomeFeature(JavaPlugin javaPlugin, RinaConfig rinaConfig) {
        this.javaPlugin = javaPlugin;
        this.welcomeService = new WelcomeService(rinaConfig.welcomeMessage());
    }

    @Override
    public void enable() {
        javaPlugin.getServer().getPluginManager().registerEvents(
                new WelcomeListener(welcomeService),
                javaPlugin
        );
    }
}
