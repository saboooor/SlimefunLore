package dev.luminescent.slimefunlore; // make sure your folder structure matches this package

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.events.SlimefunItemSpawnEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.ArrayList;

public class SlimefunLore extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("SlimefunLore enabled!");
    }

    // Adds the lore line to a Slimefun item
    private void addLore(ItemStack item) {
        if (item == null || SlimefunItem.getOptionalByItem(item).isEmpty()) return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        List<String> lore = meta.hasLore() ? new ArrayList<>(meta.getLore()) : new ArrayList<>();

        String line = "§9Slimefun"; // Customize icon/text here
        if (!lore.contains(line)) {
            getLogger().info("lore added to item: " + item.getType());
            lore.add(line);
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
    }

    // Trigger when player picks up an item
    @EventHandler
    public void onPickUp(PlayerPickupItemEvent e) {
        addLore(e.getItem().getItemStack());
    }

    // Trigger when item is crafted
    @EventHandler
    public void onCraft(PrepareItemCraftEvent e) {
        addLore(e.getInventory().getResult());
    }

    // Trigger when item is clicked in inventory
    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (e.getCurrentItem() != null) addLore(e.getCurrentItem());
    }

    // Trigger when Slimefun item is created
    @EventHandler
    public void onSlimefunItemSpawn(SlimefunItemSpawnEvent e) {
        getLogger().info("lore added cuz item spawn");
        ItemStack item = e.getItemStack();

        addLore(item);
    }
}