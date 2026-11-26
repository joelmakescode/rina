package de.jmc.rina.config.permissions;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GroupsLoader {
    public static Map<String, Group> load(JavaPlugin javaPlugin) throws IOException, InvalidConfigurationException {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.load(new File(javaPlugin.getDataFolder(), "groups.yml"));
        return parse(yaml);
    }

    static Map<String, Group> parse(ConfigurationSection root) {
        ConfigurationSection section = root.getConfigurationSection("groups");
        if (section == null) {
            throw new IllegalArgumentException("groups.yml: Section 'groups' is missing");
        }

        Map<String, Group> groups = new HashMap<>();
        for (String name : section.getKeys(false)) {
            ConfigurationSection entry = section.getConfigurationSection(name);
            if (entry == null) {
                throw new IllegalArgumentException("groups.yml: Group '" + entry + "' is empty");
            }

            groups.put(name, new Group(name, List.copyOf(entry.getStringList("inherits")), List.copyOf(entry.getStringList("permissions"))));
        }
        return Map.copyOf(groups);
    }

    private GroupsLoader(){}
}
