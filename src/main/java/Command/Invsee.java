package Command;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Invsee implements CommandExecutor {
    public Invsee() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("Om.system.invsee")) {
            if (args.length == 1) {
                Player target = Bukkit.getPlayer(args[0]);
                if (target != null) {
                    p.playSound(p.getLocation(), Sound.BLOCK_CHEST_OPEN, 3.0F, 2.0F);
                    p.openInventory(target.getInventory());
                } else {
                    p.sendMessage(Main.prefix + "§7Dieser Spieler ist nicht online oder existiert nicht");
                }
            } else {
                p.sendMessage(Main.prefix + "§7Bitte benutze /invsee <player>");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperm);
        }

        return true;
    }
}
