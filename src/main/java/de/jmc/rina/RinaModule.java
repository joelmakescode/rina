package de.jmc.rina;

import de.jmc.rina.config.RinaConfig;
import de.jmc.rina.config.permissions.Group;
import de.jmc.rina.config.permissions.GroupsLoader;
import de.jmc.rina.engines.EngineRegistry;
import de.jmc.rina.engines.player.block.BlockInteractionEngine;
import de.jmc.rina.engines.player.item.ItemInteractionEngine;
import de.jmc.rina.engines.player.permissions.PermissionsEngine;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.Map;

public final class RinaModule {
    public static EngineRegistry create(JavaPlugin javaPlugin) throws IOException, InvalidConfigurationException {
        RinaConfig rinaConfig = RinaConfig.load(javaPlugin.getConfig());
        Map<String, Group> permissionGroups = GroupsLoader.load(javaPlugin);

        EngineRegistry engineRegistry = new EngineRegistry();

        engineRegistry.register(new BlockInteractionEngine(javaPlugin));
        engineRegistry.register(new ItemInteractionEngine(javaPlugin));
        engineRegistry.register(new PermissionsEngine(javaPlugin, permissionGroups));

        return engineRegistry;
    }
}
