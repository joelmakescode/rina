package de.jmc.rina.feature.welcome;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class WelcomeService {
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private final String template;

    public WelcomeService(String template) {
        this.template = template;
    }

    public Component messageFor(String playerName) {
        return miniMessage.deserialize(template, Placeholder.unparsed("player", playerName));
    }
}
