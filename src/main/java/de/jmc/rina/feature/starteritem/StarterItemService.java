package de.jmc.rina.feature.starteritem;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.key.Key;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class StarterItemService {
    private static final Key MODEL = Key.key("rina", "test_sword");

    public ItemStack createItem() {
        ItemStack item = ItemStack.of(Material.WOODEN_SWORD);
        item.setData(DataComponentTypes.ITEM_MODEL, MODEL);
        return item;
    }
}
