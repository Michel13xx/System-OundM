package Command;


import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Getpos implements CommandExecutor {
    public Getpos() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("Om.system.getpos")) {
            if (args.length == 1) {
                Player target = Bukkit.getPlayer(args[0]);
                if (target != null) {
                    p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 3.0F, 2.0F);
                    p.sendMessage("§3X: §a" + target.getLocation().getX());
                    p.sendMessage("§3Y: §a" + target.getLocation().getY());
                    p.sendMessage("§3Z: §a" + target.getLocation().getZ());
                    p.sendMessage("§3World: §a" + target.getLocation().getWorld());
                } else {
                    p.sendMessage(Main.prefix + "§7Dieser Spieler ist nicht online oder existiert nicht");
                }
            } else {
                p.sendMessage(Main.prefix + "§7Bitte benutze /getpos <player>");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperm);
        }

        return true;
    }
}
