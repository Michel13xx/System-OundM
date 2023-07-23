package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandSpy implements CommandExecutor {
    public CommandSpy() {
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (p.hasPermission("Om.crea.spy")) {
                if (Main.commandspyList.contains(p)) {
                    Main.commandspyList.remove(p);
                    p.sendMessage(Main.prefix + "Du siehst nun Keine Befehle mehr!");
                } else {
                    Main.commandspyList.add(p);
                    p.sendMessage(Main.prefix + "§3Du siehst nun alle Befehle von anderen im Chat!");
                }
            } else {
                p.sendMessage(Main.noperm);
            }
        }

        return false;
    }
}