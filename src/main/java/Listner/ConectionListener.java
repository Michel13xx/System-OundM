package Listner;


import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConectionListener implements Listener {


    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        //Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");

        //event.setJoinMessage(event.getPlayer().getDisplayName() + "Hat denn server betreden");
        event.setJoinMessage(null);
        //Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §2Hat denn server betreden");
        //event.getPlayer().sendMessage("Schön das du dar bist (:");

        if (event.getPlayer().hasPermission("om.join.mem")) {
            event.getPlayer().setDisplayName("§7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §2Hat den Server Betreten.");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");
        }

        if (event.getPlayer().hasPermission("om.join.admin")) {
            event.getPlayer().setDisplayName("§4[Admin] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName()+ " §4hat den Server betreten. Benehmt euch anständig.");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");
        }
        if (event.getPlayer().hasPermission("om.join.Mod")) {
            event.getPlayer().setDisplayName("§6[Mod] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §6Hat den Server Betreten. Nervt sie nicht zu sehr!");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");
        }
        if (event.getPlayer().hasPermission("om.join.Tech")) {
            event.getPlayer().setDisplayName("§1[Tech] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §1Hat den Server Betreten. Fuer Technische Frage bitte nicht fragen!");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");
        }
        if (event.getPlayer().hasPermission("om.join.baumeister")) {
            event.getPlayer().setDisplayName("§3[Master§7-§3Architekt] §7"+ event.getPlayer().getName());
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Betreden");
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §3Hat den Server Betreten. Fuer Architekt Frage bitte nicht fragen!");
        }

    }
    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
       // Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");

        event.setQuitMessage(null);
        //Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + "§2Hat denn server Verlasen");

        if (event.getPlayer().hasPermission("om.join.admin")) {
            event.getPlayer().setDisplayName("§4[Admin] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §4Hat den Server Verlassen. Ihr koennt euch wieder Ausslassen!.");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");
        }
        if (event.getPlayer().hasPermission("om.join.mem")) {
            event.getPlayer().setDisplayName("§7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §2Hat den Server Verlassen.");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");
        }
        if (event.getPlayer().hasPermission("om.join.Mod")) {
            event.getPlayer().setDisplayName("§6[Mod] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §6Hat den Server Verlassen. Ihr seid jetzt Hilflos am Server !");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");
        }
        if (event.getPlayer().hasPermission("om.join.Tech")) {
            event.getPlayer().setDisplayName("§1[Tech] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §1Hat den Server Verlassen. Hinter lassen sie Bitte keine Nachricht!");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");
        }
        if (event.getPlayer().hasPermission("om.join.baumeister")) {
            event.getPlayer().setDisplayName("§e[Baumeister] §7"+ event.getPlayer().getName());
            Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + " §eHat den Server Verlassen. Hinter lassen sie Bitte keine Nachricht!");
            Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn Server Verlassen");
        }
    }

}


