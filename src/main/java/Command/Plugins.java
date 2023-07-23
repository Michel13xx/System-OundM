package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Plugins implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            commandSender.sendMessage(Main.prefix + Main.noperm);
        } else {
            commandSender.sendMessage(Main.prefix + "§System §7 1.0 §3Bx MICHEL");
        }

        return true;
    }
}
