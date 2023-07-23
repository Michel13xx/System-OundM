package Command;


import java.io.File;
import java.io.IOException;
import java.util.Iterator;

import de.michel.system.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class Warp implements CommandExecutor {
    private File file = new File("plugins/System", "warps.yml");
    private FileConfiguration cfg;

    public Warp() {
        this.cfg = YamlConfiguration.loadConfiguration(this.file);
    }

    public boolean onCommand(CommandSender cs, Command cmd, String label, String[] args) {
        Player player = null;
        if (cs instanceof Player) {
            player = (Player)cs;
        }

        String str;
        if (label.equalsIgnoreCase("warp")) {
            if (player != null) {
                if (player.hasPermission("Om.system.warp")) {
                    if (args.length == 1) {
                        str = "warps." + args[0].toLowerCase() + ".";

                        try {
                            World w = Bukkit.getWorld(this.cfg.getString(str + "world"));
                            if (w == null) {
                                player.sendMessage(Main.prefix + "§cDiese Welt existiert nicht");
                                return true;
                            }

                            double x = this.cfg.getDouble(str + "x");
                            double y = this.cfg.getDouble(str + "y");
                            double z = this.cfg.getDouble(str + "z");
                            double yaw = this.cfg.getDouble(str + "yaw");
                            double pitch = this.cfg.getDouble(str + "pitch");
                            Location loc = new Location(w, x, y, z, (float)yaw, (float)pitch);
                            player.teleport(loc);
                            player.sendMessage(Main.prefix + "§7Du hast dich zum Warp §e" + args[0].toLowerCase() + "§7teleportiert");
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 3.0F, 2.0F);
                        } catch (NullPointerException var21) {
                            cs.sendMessage(Main.prefix + "§7Der warp: §e" + args[0].toLowerCase() + " §7existiert nicht");
                        }
                    } else {
                        player.sendMessage(Main.prefix + "§7Bitte benutze /warp <warpname>");
                    }
                } else {
                    player.sendMessage(Main.prefix + Main.noperm);
                }
            } else {
                cs.sendMessage(Main.prefix + "§cDu musst ein Spieler sein");
            }
        } else {
            String warp;
            if (label.equalsIgnoreCase("setwarp")) {
                if (player != null) {
                    if (player.hasPermission("Om.system.setwarp")) {
                        if (args.length == 1) {
                            Location loc = player.getLocation();
                            warp = "warps." + args[0].toLowerCase() + ".";
                            this.cfg.set(warp + "world", loc.getWorld().getName());
                            this.cfg.set(warp + "x", loc.getX());
                            this.cfg.set(warp + "y", loc.getY());
                            this.cfg.set(warp + "z", loc.getZ());
                            this.cfg.set(warp + "yaw", loc.getYaw());
                            this.cfg.set(warp + "pitch", loc.getPitch());

                            try {
                                this.cfg.save(this.file);
                                cs.sendMessage(Main.prefix + "§7Der Warp: §e" + args[0].toLowerCase() + " §7ist erfolgreich gesetzt worden");
                            } catch (IOException var20) {
                                var20.printStackTrace();
                            }
                        } else {
                            player.sendMessage(Main.prefix + "§eBitte benutze /setwarp <warpname>");
                        }
                    } else {
                        player.sendMessage(Main.prefix + Main.noperm);
                    }
                } else {
                    cs.sendMessage(Main.prefix + "§7Du musst ein Spieler sein!");
                }
            } else if (label.equalsIgnoreCase("delwarp")) {
                if (player.hasPermission("Om.system.delwarp")) {
                    if (args.length == 1) {
                        this.cfg.set("warps." + args[0].toLowerCase(), (Object)null);

                        try {
                            this.cfg.save(this.file);
                            cs.sendMessage(Main.prefix + "§7Der Warp: §e" + args[0].toLowerCase() + " §7wurde erfolgreich gelöscht");
                        } catch (IOException var19) {
                            var19.printStackTrace();
                        }
                    } else {
                        player.sendMessage(Main.prefix + "§7Bitte benutze /delwarp <warpname>");
                    }
                } else {
                    player.sendMessage(Main.prefix + Main.noperm);
                }
            } else if (label.equalsIgnoreCase("warps") && player.hasPermission("Om.system.warps")) {
                str = "warps: ";

                for(Iterator var24 = this.cfg.getConfigurationSection("warps.").getKeys(false).iterator(); var24.hasNext(); str = str + warp + " ") {
                    warp = (String)var24.next();
                }

                cs.sendMessage(str);
            }
        }

        return false;
    }
}
