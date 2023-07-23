package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class system implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            commandSender.sendMessage(Main.prefix + "System  §7 1.0 §3By MICHEL13XX");
            commandSender.sendMessage(Main.prefix + "DC  §7https://discord.gg/DxmZzCTnYn");
        } else {
            commandSender.sendMessage(Main.prefix + "§System §7 1.0 §3By MICHEL");
        }

        return true;
    }
}
