package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Color implements CommandExecutor {


    public Color() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.Color") && !p.hasPermission("Om.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
                System.out.println("§cKeine Rechte");
            } else {
                p.sendMessage(Main.prefix + "");
                p.sendMessage("§c===============================");
                p.sendMessage("§f §1&1             §d&d");
                p.sendMessage("§f §2&2             §f&f");
                p.sendMessage("§f §3&3             §l&l");
                p.sendMessage("§f §4&4             §n&n");
                p.sendMessage("§f §5&5             §r&r Rest");
                p.sendMessage("§f §6&6             §k&k §r&k");
                p.sendMessage("§f §7&7             §m&m");
                p.sendMessage("§f §8&8             §o&o");
                p.sendMessage("§f §9&9");
                p.sendMessage("§f §b&b             ");
                p.sendMessage("§c===============================");
                p.sendMessage(Main.prefix);
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
