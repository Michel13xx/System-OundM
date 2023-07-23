package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class spenden implements CommandExecutor{


    public spenden() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.Spnden") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.sendMessage(Main.prefix + "§3Ihr wollt MICHEL unterstützen?  Dies könnt ihr unter §f https://deinserverhost.de/store/?m=cashbox&user=24704&hash=907042dd74 §3machen. Danke!");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
