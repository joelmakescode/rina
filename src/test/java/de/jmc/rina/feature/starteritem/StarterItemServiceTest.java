package de.jmc.rina.feature.starteritem;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.key.Key;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

import static org.assertj.core.api.Assertions.assertThat;

class StarterItemServiceTest {
    @BeforeEach
    void setUp() {
        MockBukkit.mock();
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    void starterItemCreatedWithCorrectData() {
        StarterItemService starterItemService = new StarterItemService();
        ItemStack testItem = starterItemService.createItem();

        assertThat(testItem.getType()).isEqualTo(Material.WOODEN_SWORD);
        assertThat(testItem.getData(DataComponentTypes.ITEM_MODEL)).isEqualTo(Key.key("rina", "test_sword"));
    }
}
