package Listner;


import de.michel.system.Main;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.Iterator;

public class CommandSpyListener implements Listener {
    public CommandSpyListener() {
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Iterator var2 = Main.commandspyList.iterator();

        while(var2.hasNext()) {
            Player player = (Player)var2.next();
            player.sendMessage(Main.prefix + "§7 " + event.getPlayer().getName() + " §c> §7" + event.getMessage());
        }

    }
}
