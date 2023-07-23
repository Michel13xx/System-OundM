package Command;


import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Tphere implements CommandExecutor {
    public Tphere() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player player = (Player)sender;
        if (player.hasPermission("Om.system.tphere")) {
            if (args.length == 1) {
                String name = args[0];
                if (Bukkit.getPlayer(name) != null) {
                    Player target = Bukkit.getPlayer(name);
                    target.teleport(player);
                    target.playSound(target.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 3.0F, 2.0F);
                    target.sendMessage(Main.prefix + "§7Erfolgreich teleportiert nach  §e" + player.getDisplayName());
                } else {
                    player.sendMessage(Main.prefix + "§7Dieser Spieler ist nicht online oder existiert nicht ");
                }
            } else {
                player.sendMessage(Main.prefix + "§7Bitte verwenden Sie /tphere <player>");
            }
        } else {
            player.sendMessage(Main.prefix + Main.noperm);
        }

        return true;
    }
}
