package Command;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class FlyCommand implements CommandExecutor{

    //Fügt die Spieler in eine Tempro. Liste womit die Spieler in einer liste sind
    public static ArrayList<Player> fly = new ArrayList<>();

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String l, String[] args) {
        Player p = (Player) s;
        if(cmd.getName().equalsIgnoreCase("fly")) {
            if(p.hasPermission("Om.system.Fly")) {
                if(args.length == 0){
                    if(fly.contains(p)) {
                        p.sendMessage(Main.prefix + "§7Du kannst nun nicht mehr Fliegen!");
                        p.setFlying(false);
                        p.setAllowFlight(false);
                        fly.remove(p);
                    }else {
                        p.sendMessage(Main.prefix + "§7 Du kannst nun Fliegen!");
                        p.setAllowFlight(true);
                        p.setFlying(true);
                        fly.add(p);
                    }
                    if(p.hasPermission("Om.system.Fly.oder"));
                }else if(args.length == 1) {
                    Player t = (Player) Bukkit.getOfflinePlayer(args[0]);

                    if(t != null) {
                        if(fly.contains(t)) {
                            p.sendMessage(Main.prefix + "§7 Der Spieler §e"+t.getName()+"§7 kann nun nicht mehr Fliegen!");
                            t.sendMessage(Main.prefix + "§7 Du kannst nun nicht mehr Fliegen!");
                            t.setFlying(false);
                            t.setAllowFlight(false);
                            fly.remove(t);
                        }else {
                            p.sendMessage(Main.prefix + "§7 Der Spieler §e"+t.getName()+"§7 kann nun Fliegen!");
                            t.sendMessage(Main.prefix + "§7 Du kannst nun Fliegen!");
                            t.setAllowFlight(true);
                            t.setFlying(true);
                            fly.add(t);
                        }
                    }else {
                        p.sendMessage(Main.prefix + " §7Der Spieler §e"+args[0]+"§7 ist leider nicht Online!!");
                    }
                }else {
                    p.sendMessage(Main.prefix + "§7Bitte verwende /fly <SpielerName>");
                }
            }else {
                p.sendMessage(Main.prefix + Main.noperm);
            }

        }
        return true;
    }
}
