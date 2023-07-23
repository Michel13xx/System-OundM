package Command;

import java.io.File;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class Spawn implements CommandExecutor {
    public Spawn() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            System.out.println(Main.prefix + "§7Du musst ein Spieler sein!");
            return true;
        } else {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.spawn")) {
                p.sendMessage(Main.prefix + Main.noperm );
                return true;
            } else {
                File file = new File("plugins//System//spawn.yml");
                if (!file.exists()) {
                    p.sendMessage(Main.prefix + "§7Bitte setze einen Spawn punkt mit /spawnpoint");
                    return true;
                } else {
                    YamlConfiguration cfg = YamlConfiguration.loadConfiguration(file);
                    Location loc = p.getLocation();
                    double x = cfg.getDouble("X");
                    double y = cfg.getDouble("Y");
                    double z = cfg.getDouble("Z");
                    double yaw = cfg.getDouble("Yaw");
                    double pitch = cfg.getDouble("Pitch");
                    String worldname = cfg.getString("Worldname");
                    World welt = Bukkit.getWorld(worldname);
                    loc.setX(x);
                    loc.setY(y);
                    loc.setZ(z);
                    loc.setYaw((float)yaw);
                    loc.setPitch((float)pitch);
                    loc.setWorld(welt);
                    p.teleport(loc);
                    p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 3.0F, 2.0F);
                    p.sendMessage(Main.prefix + "§7Du bist nun am Spawn");
                    return true;
                }
            }
        }
    }
}
