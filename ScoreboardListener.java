package com.example.moneysidebar;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scoreboard.*;

public class ScoreboardListener implements Listener {

    private final MoneySidebar plugin;

    public ScoreboardListener(MoneySidebar plugin) {
        this.plugin = plugin;
        startUpdateTask();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        updateScoreboard(event.getPlayer());
    }

    public void updateScoreboard(Player player) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard board = manager.getNewScoreboard();
        
        // Create the sidebar objective
        Objective obj = board.registerNewObjective("money", "dummy", ChatColor.GOLD + "" + ChatColor.BOLD + "ECONOMY");
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        // Get the player's balance from Vault
        double balance = MoneySidebar.getEconomy().getBalance(player);

        // Line 1: Empty spacer
        Score spacer = obj.getScore(" ");
        spacer.setScore(3);

        // Line 2: Label
        Score label = obj.getScore(ChatColor.WHITE + "Balance:");
        label.setScore(2);

        // Line 3: The actual money
        Score money = obj.getScore(ChatColor.GREEN + "$" + String.format("%.2f", balance));
        money.setScore(1);

        player.setScoreboard(board);
    }

    private void startUpdateTask() {
        // Update every 20 ticks (1 second) to keep the balance fresh
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                updateScoreboard(player);
            }
        }, 0L, 20L);
    }
}
