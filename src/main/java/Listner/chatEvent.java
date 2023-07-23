package Listner;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class chatEvent implements Listener {

  @EventHandler
    public void onChat(AsyncPlayerChatEvent e){
      e.setFormat(e.getPlayer().getDisplayName() + PlaceholderAPI.setPlaceholders ( e.getPlayer() ,"%luckperms_suffix%" ) +  " §8>>>§f " + ChatColor.translateAlternateColorCodes( '&' , e.getMessage()));


    }


    }


