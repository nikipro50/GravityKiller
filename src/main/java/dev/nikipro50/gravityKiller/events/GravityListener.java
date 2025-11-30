package dev.nikipro50.gravityKiller.events;

import org.bukkit.Material;
import org.bukkit.entity.FallingBlock;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityChangeBlockEvent;

public class GravityListener implements Listener
{
    @EventHandler
    public void onFalling(EntityChangeBlockEvent event)
    {
        if (!(event.getEntity() instanceof FallingBlock fallingBlock)) return;

        Material type = fallingBlock.getBlockData().getMaterial();
        if (!type.hasGravity()) return;

        event.setCancelled(true);
        event.getBlock().setType(type);
    }
}
