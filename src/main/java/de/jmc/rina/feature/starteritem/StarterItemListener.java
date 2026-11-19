package de.jmc.rina.feature.starteritem;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

public class StarterItemListener implements Listener {
    private final StarterItemService starterItemService;

    public StarterItemListener(StarterItemService starterItemService) {
        this.starterItemService = starterItemService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (!player.hasPlayedBefore()) {
            ItemStack itemToGive = starterItemService.createItem();
            player.getInventory().setItemInMainHand(itemToGive);
        }
    }
}
