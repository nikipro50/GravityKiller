package dev.nikipro50.gravityKiller;

import dev.nikipro50.gravityKiller.events.GravityListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class GravityKiller extends JavaPlugin
{

    @Override
    public void onEnable()
    {
        Bukkit.getPluginManager().registerEvents(new GravityListener(), this);
        Bukkit.getConsoleSender().sendMessage("§2[GravityKiller] §aPlugin Enabled.");
    }

    @Override
    public void onDisable()
    {
        Bukkit.getConsoleSender().sendMessage("§4[GravityKiller] §cPlugin Disabled.");
    }
}
