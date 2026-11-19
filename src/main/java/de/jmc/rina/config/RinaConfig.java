package de.jmc.rina.config;

import java.time.Duration;
import org.bukkit.configuration.file.FileConfiguration;

public record RinaConfig(Duration autoSaveInterval, String welcomeMessage) {
    public static RinaConfig load(FileConfiguration fileConfiguration) {
        int autosaveMinutes = fileConfiguration.getInt("autosave-minutes", 5);
        if (autosaveMinutes < 1) {
            throw new IllegalArgumentException(
                    "autosave-minutes must be at least 1 minute long, but it is" + autosaveMinutes);
        }

        String welcomeMessage = fileConfiguration.getString("welcome.message", "<green>Welcome, <player>!");
        return new RinaConfig(Duration.ofMinutes(autosaveMinutes), welcomeMessage);
    }
}
