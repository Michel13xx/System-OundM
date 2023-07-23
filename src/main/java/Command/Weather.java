package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Weather implements CommandExecutor {
    public Weather() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("Om.system.weather")) {
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("sun")) {
                    p.getWorld().setStorm(false);
                    p.getWorld().setThundering(false);
                    p.sendMessage(Main.prefix + "§3Das Wetter ist jetzt sonnig");
                } else if (args[0].equalsIgnoreCase("rain")) {
                    p.getWorld().setStorm(true);
                    p.getWorld().setThundering(false);
                    p.sendMessage(Main.prefix + "§7Das Wetter ist jetzt regnerisch");
                } else {
                    p.sendMessage(Main.prefix + "§7Bitte benutze /weather <sun/rain>");
                }
            } else {
                p.sendMessage(Main.prefix + "§7Bitte benutze /weather <sun/rain>");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperm);
        }

        return true;
    }
}
