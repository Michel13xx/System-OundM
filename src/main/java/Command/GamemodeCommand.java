package Command;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String l, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (p.hasPermission("Om.system.gamemode")) {
                if (args.length == 0) {
                    p.sendMessage(Main.prefix + "§3  /gamemode 0 | 1 | 2 | 3 <Spieler>");
                } else if (args.length == 1) {

                    if (args[0].equalsIgnoreCase("0")) {
                        p.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e0");
                        p.setGameMode(GameMode.SURVIVAL);
                    } else if (args[0].equalsIgnoreCase("1")) {
                        if (p.hasPermission("Om.system.gamemode.1")){
                        p.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e1");
                        p.setGameMode(GameMode.CREATIVE);}
                    } else if (args[0].equalsIgnoreCase("2")){
                        if (p.hasPermission("Om.system.gamemode.2")){;
                        p.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e2");
                        p.setGameMode(GameMode.ADVENTURE);}
                    } else if (args[0].equalsIgnoreCase("3")){
                        if (p.hasPermission("Sommer.system.gamemode.3")){;
                        p.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e3");
                        p.setGameMode(GameMode.SPECTATOR);}
                    } else {
                        p.sendMessage(Main.prefix + "§7  /gamemode 0 | 1 | 2 | 3");
                    }

                    if (p.hasPermission("Om.system.gamemode.oder"));
                } else if (args.length == 2) {
                    Player t = Bukkit.getPlayer(args[1]);
                    if (t != null) {
                        if (args[0].equalsIgnoreCase("0")) {
                            p.sendMessage(Main.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §e0 §7gegeben!");
                            t.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e0");
                            t.setGameMode(GameMode.SURVIVAL);
                        } else if (args[0].equalsIgnoreCase("1")) {
                            p.sendMessage(Main.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §e1 §7gegeben!");
                            t.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§e: §e1");
                            t.setGameMode(GameMode.CREATIVE);
                        } else if (args[0].equalsIgnoreCase("2")) {
                            p.sendMessage(Main.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §e2 §7gegeben!");
                            t.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§c: §e2");
                            t.setGameMode(GameMode.ADVENTURE);
                        } else if (args[0].equalsIgnoreCase("3")) {
                            if (p.hasPermission("Om.system.gamemode.oder.3"));
                            p.sendMessage(Main.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §e3 §7gegeben!");
                            t.sendMessage(Main.prefix + "§7 Du bist nun im Gamemode§c: §e3");
                            t.setGameMode(GameMode.SPECTATOR);
                        } else {
                            p.sendMessage(Main.prefix + "§7  /gamemode 0 | 1 | 2 | 3");
                        }
                    } else {
                        p.sendMessage(Main.prefix + "§7 Der Spieler ist leider nicht Online!");
                    }
                } else {
                    p.sendMessage(Main.prefix + "§7  /gamemode 0 | 1 | 2 | 3 <Spieler>");
                }
            } else {
                p.sendMessage(Main.prefix + Main.noperm);
            }
        }
        return false;
    }
}
