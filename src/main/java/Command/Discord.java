package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Discord implements CommandExecutor{


    public Discord() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.dc") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.sendMessage(Main.prefix + "§3Unser dc server https://discord.gg/gqxraMuhNU");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
