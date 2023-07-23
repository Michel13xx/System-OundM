package Command;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Tell implements CommandExecutor {

    String message = "";


    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player) sender;
        if(args.length >= 2) {
            Player target = Bukkit.getPlayer(args[0]);

            if(target != null) {

                for(int i = 1; i < args.length; i++) {
                    message = message + args[1] +" ";
                }
                p.sendMessage(Main.prefix + "§7du -->§3"+ target.getName() + "§7>> §f" + message);
                target.sendMessage(Main.prefix + "§3" + p.getName()+ "§7-> §f " + message );

                message = "";

            } else {
                p.sendMessage(Main.prefix + "§7Der Spieler §e" + args[0] + " §7ist nicht auf Server");
            }
        }

        return false;
    }
}
