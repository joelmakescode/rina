package de.jmc.rina.feature.welcome;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class WelcomeListener implements Listener {
    private final WelcomeService welcomeService;

    public WelcomeListener(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        e.joinMessage(null);

        Player player = e.getPlayer();
        player.sendMessage(welcomeService.messageFor(player.getName()));
    }
}
