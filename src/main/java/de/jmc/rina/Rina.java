package de.jmc.rina;

import de.jmc.rina.engines.EngineRegistry;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;


public class Rina extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        EngineRegistry engineRegistry;
        try {
            engineRegistry = RinaModule.create(this);
        } catch (IOException | InvalidConfigurationException e) {
            getLogger().severe(e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        engineRegistry.enableAll();
    }
}
