package com.example.donutsshop;

// Made from CodersLab - Join our Discord: https://discord.gg/FYv6kDJg3Y


import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class DonutsShop extends JavaPlugin implements Listener {

    private Inventory shopInventory;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        createShopInventory();
    }

    @Override
    public void onDisable() {
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (label.equalsIgnoreCase("shop")) {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                player.openInventory(shopInventory);
            }
            return true;
        }
        return false;
    }

    private void createShopInventory() {
        shopInventory = Bukkit.createInventory(null, 54, "Donuts Shop");
        // Add items to shop inventory
        shopInventory.setItem(0, createItemStack(Material.DIAMOND, "Diamond", 10));
        shopInventory.setItem(1, createItemStack(Material.GOLD_INGOT, "Gold Ingot", 5));
        shopInventory.setItem(2, createItemStack(Material.IRON_INGOT, "Iron Ingot", 5));
        // Add more items...
    }

    private ItemStack createItemStack(Material material, String name, int price) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(name);
        List<String> lore = new ArrayList<>();
        lore.add("Price: " + price);
        itemMeta.setLore(lore);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Send message to player when they join
        event.getPlayer().sendMessage("Welcome to the server! Type /shop to open the shop.");
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().equals(shopInventory)) {
            event.setCancelled(true);
            // Handle shop item clicks
            if (event.getCurrentItem() != null) {
                // Get item price and perform purchase logic
                int price = getPrice(event.getCurrentItem());
                if (price > 0) {
                    // Perform purchase logic
                    event.getWhoClicked().sendMessage("You purchased " + event.getCurrentItem().getType() + " for " + price);
                }
            }
        }
    }

    private int getPrice(ItemStack itemStack) {
        // Get price from item lore
        if (itemStack.getItemMeta().hasLore()) {
            List<String> lore = itemStack.getItemMeta().getLore();
            for (String line : lore) {
                if (line.startsWith("Price: ")) {
                    return Integer.parseInt(line.substring(7));
                }
            }
        }
        return 0;
    }
}