package de.jmc.rina.feature.starteritem;

import de.jmc.rina.Rina;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;
import org.mockbukkit.mockbukkit.entity.PlayerMock;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class StarterItemListenerTest {
    private ServerMock serverMock;
    private StarterItemService starterItemService;

    @BeforeEach
    void setUp() {
        this.serverMock = MockBukkit.mock();
        MockBukkit.load(Rina.class);
        this.starterItemService = new StarterItemService();
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    void giveStarterItemInMainHandAtJoin() {
        PlayerMock player = serverMock.addPlayer("Test");
        ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        assertThat(itemInMainHand.getType()).isEqualTo(Material.WOODEN_SWORD);
    }

    @Test
    void secondJoin_PlayerHasOnlyOneStarterItem() {
        PlayerMock player = serverMock.addPlayer("Test");
        player.getInventory().setItemInMainHand(ItemStack.of(Material.DIRT));

        player.disconnect();
        player.reconnect();

        assertThat(player.hasPlayedBefore()).isTrue();
        assertThat(player.getInventory().getItemInMainHand().getType()).isEqualTo(Material.DIRT);
    }
}
