package Command;

import de.michel.system.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Server implements CommandExecutor{


    public Server() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.Server") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.sendMessage(Main.prefix + "");
                p.sendMessage("§fArbeitsspeicher25GB");
                p.sendMessage("§f6 vCores Intel Xeon/AMD Epyc");
                p.sendMessage("§fSSD Speicher 250GB");
                p.sendMessage("§fBetriebssystem Debian10-64Bit");
                p.sendMessage("§fip om.dsh.gg ");
                p.sendMessage("§fVersion §4 1.8.1");
                p.sendMessage("§2");
                p.sendMessage("§6Noch auf der Suche nach einem günstigen Server?\n" +
                        "\n" +
                        "Dann schau Hier ");
                p.sendMessage("§3https://deinserverhost.de/store/aff.php?aff=3193");
                p.sendMessage(Main.prefix);
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
