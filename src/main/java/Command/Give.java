package Command;


import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class Give implements CommandExecutor {
    public Give() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("Om.system.give")) {
            if (args.length == 2) {
                Player target = Bukkit.getPlayer(args[0]);
                if (target != null) {
                    int ID = Integer.parseInt(args[0]);
                    ItemStack item = new ItemStack(Material.getMaterial(String.valueOf(ID)));
                    target.getInventory().addItem(new ItemStack[]{item});
                    p.playSound(p.getLocation(), Sound.ENTITY_ITEM_PICKUP, 3.0F, 2.0F);
                } else {
                    p.sendMessage(Main.prefix + "§7Dieser Spieler ist nicht online oder existiert nicht");
                }
            } else {
                p.sendMessage(Main.prefix + "§7Bitte benutze /give <player> <ID>!");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperm);
        }

        return true;
    }
}
