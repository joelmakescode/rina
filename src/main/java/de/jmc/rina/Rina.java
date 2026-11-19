package de.jmc.rina;

import de.jmc.rina.config.RinaConfig;
import de.jmc.rina.feature.Feature;
import de.jmc.rina.feature.starteritem.StarterItemFeature;
import de.jmc.rina.feature.welcome.WelcomeFeature;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class Rina extends JavaPlugin {
    private final List<Feature> features = new ArrayList<>();

    @Override
    public void onEnable() {
        saveDefaultConfig();

        RinaConfig rinaConfig;
        try {
            rinaConfig = RinaConfig.load(getConfig());
        } catch (IllegalArgumentException e) {
            getLogger().severe("Invalid config.yml: " + e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        features.add(new WelcomeFeature(this, rinaConfig));
        features.add(new StarterItemFeature(this));

        for (Feature feature: features) {
            feature.enable();
        }
    }

    @Override
    public void onDisable() {

    }
}
