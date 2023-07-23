package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class night implements CommandExecutor {
    public night() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.night") && !p.hasPermission("Om.system.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.getWorld().setTime(13000L);
                p.sendMessage(Main.prefix + "§7Du hast die Zeit auf §eNacht §7gestellt.");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}

