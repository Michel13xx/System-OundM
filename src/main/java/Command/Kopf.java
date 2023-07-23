package Command;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class Kopf implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label1, String[] args) {

        if(sender instanceof Player) {
            Bukkit.getConsoleSender().sendMessage("Du Musst ein Spieler sein");
        }
        Player p = (Player) sender;

        if(!p.hasPermission("om.systerm.kopf")) {
           p.sendMessage(Main.prefix + Main.noperm);
           return true;
        }
        if(args.length == 1) {
            ItemStack is = new ItemStack(Material.LEGACY_SKULL_ITEM, 1, (short) 3);
            SkullMeta im = (SkullMeta)is.getItemMeta();
            im.setOwner(args[0]);
            im.setDisplayName(args[0]);
            is.setItemMeta(im);
            p.getInventory().addItem(new ItemStack[] {is});
            p.updateInventory();
            return true;
        } else {
            p.sendMessage("§7Verwendung: §e/kopf <Spieler>");
            return true;
        }


    }
}
