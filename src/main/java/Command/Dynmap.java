package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Dynmap implements CommandExecutor{


    public Dynmap() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.dynmap") && !p.hasPermission("om.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.sendMessage(Main.prefix + "§7Unser §eDynmap §7 http://minecraft-om.dsh.gg:8123/");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
