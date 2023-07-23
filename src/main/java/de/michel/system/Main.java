package de.michel.system;

import Command.*;
import Listner.CommandSpyListener;
import Listner.ConectionListener;
import Listner.chatEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;
import util.Broadcaster;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class Main extends JavaPlugin implements Listener {
    Scoreboard sb;


    public static String prefix = "§8[§bO §7 & §b M§8]§7";
    public static String noperm = "§cJa Klar,als ob du das könntest 0,o";
    public static String noPlayer = "§7 Der Spieler ist leider nicht Online!";
    public static HashMap<Player, Player> tpa = new HashMap();
    public static final List<Player> commandspyList = new ArrayList();
    public static String prefix1;


    @Override
    public void onEnable() {

        Bukkit.getConsoleSender().sendMessage(Main.prefix + "");
        System.out.println(" §2Dieses tolle Plugin wurde jetzt gestartet! ");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§aDas Plugin wurde erfolgreich gestartet!");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§1Build by Michel");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "");
        Bukkit.getPluginManager().registerEvents(new chatEvent() , this);
        // Plugin startup logic

        getServer().getPluginManager().registerEvents(new ConectionListener(), this);
        getServer().getPluginManager().registerEvents(new CommandSpyListener(), this);
        this.getCommand("commandspy").setExecutor(new Command.CommandSpy());
        this.getCommand("gamemode").setExecutor(new GamemodeCommand());
        Bukkit.getPluginManager().registerEvents(this, this);
        getCommand("Feed").setExecutor(new FeedCommand());
        getCommand("essen").setExecutor(new FeedCommand());
        getCommand("Kopf").setExecutor(new Kopf());
        getCommand("Food").setExecutor(new FeedCommand());
        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("night").setExecutor(new night());
        getCommand("Tag").setExecutor(new Tag());
        getCommand("System").setExecutor(new system());
        getCommand("Serverinfo").setExecutor(new Server());
        getCommand("color").setExecutor(new Color());
        getCommand("Server-info").setExecutor(new Server());
        getCommand("heal").setExecutor(new HealCommand());
        getCommand("day").setExecutor(new day());
        this.getCommand("invsee").setExecutor(new Invsee());
        this.getCommand("setspawn").setExecutor(new setspawn());
        getCommand("Tell").setExecutor(new Tell());
        getCommand("msg").setExecutor(new Tell());
        getCommand("unterstützung").setExecutor(new spenden());
        getCommand("dc").setExecutor(new Discord());
        getCommand("TP").setExecutor(new TP());
        getCommand("Tphere").setExecutor(new Tphere());
        getCommand("discord").setExecutor(new Discord());
        getCommand("Spenden").setExecutor(new spenden());
        getCommand("Webkarte").setExecutor(new Dynmap());
        getCommand("Dynmap-link").setExecutor(new Dynmap());
        this.getCommand("enderchest").setExecutor(new EnderchestCommand());
        this.getCommand("ec").setExecutor(new EnderchestCommand());
        this.getCommand("weather").setExecutor(new Weather());
        this.getCommand("getpos").setExecutor(new Getpos());
        this.getCommand("gm").setExecutor(new GamemodeCommand());
        this.getCommand("spawn").setExecutor(new Spawn());
        this.getCommand("setspawn").setExecutor(new setspawn());
        this.getCommand("give").setExecutor(new Give());
        this.getCommand("warp").setExecutor(new Warp());

        new Broadcaster(this).startBroadcast();



        sb = Bukkit.getScoreboardManager().getNewScoreboard();

        sb.registerNewTeam("00000Admin");
        sb.registerNewTeam("00001Mod");
        sb.registerNewTeam("00002Tech");
        sb.registerNewTeam("00003ATech");
        sb.registerNewTeam("00004Baumeister");
        sb.registerNewTeam("00005Pro");
        sb.registerNewTeam("00006VIP");
        sb.registerNewTeam("00007Streamer");
        sb.registerNewTeam("00008Mem");
        sb.registerNewTeam("00009Gast");

        sb.getTeam("00000Admin").setPrefix("§4[Admin] §7");
        sb.getTeam("00000Admin").setColor(ChatColor.GRAY);
        sb.getTeam("00001Mod").setPrefix("§6[Mod] §7");
        sb.getTeam("00001Mod").setColor(ChatColor.GRAY);
        sb.getTeam("00002Tech").setPrefix("§1[Tech] §7");
        sb.getTeam("00002Tech").setColor(ChatColor.GRAY);
        sb.getTeam("00003ATech").setPrefix("§1[ATech] §7");
        sb.getTeam("00003ATech").setColor(ChatColor.GRAY);
        sb.getTeam("00004Baumeister").setPrefix("§3[M§7-§3A] §7");
        sb.getTeam("00004Baumeister").setColor(ChatColor.GRAY);
        sb.getTeam("00005Pro").setPrefix("§a[Pro] §7");
        sb.getTeam("00005Pro").setColor(ChatColor.GRAY);
        sb.getTeam("00006VIP").setPrefix("§3[VIP] §7");
        sb.getTeam("00006VIP").setColor(ChatColor.GRAY);
        sb.getTeam("00007Streamer").setPrefix("§d[Streamer] §7");
        sb.getTeam("00007Streamer").setColor(ChatColor.GRAY);
        sb.getTeam("00008Mem").setPrefix("§2[MEM] §7");
        sb.getTeam("00008Mem").setColor(ChatColor.GRAY);
        sb.getTeam("00009Gast").setPrefix("§d[Besucher] §7");
        sb.getTeam("00009Gast").setColor(ChatColor.GRAY);


        if(!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        File file  = new File(getDataFolder(),"config1.yml");

        if(!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }

            YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file);
            yamlConfiguration.options().copyDefaults(true);
            yamlConfiguration.addDefault("prefix1", "&1[&3Test&1] ");


            try {
                yamlConfiguration.save(file);
            } catch (IOException e) {
                e.printStackTrace();
            }



        }
    }
    @Override
    public void onDisable() {
        // Plugin shutdown logic
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§aDas Plugin wurde erfolgreich gestop!");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§1Build by Michel");
    }
    @EventHandler
    public void onJoin(PlayerJoinEvent e)
    {
        setPrefix(e.getPlayer());

    }

    private void setPrefix(Player p)
    {
        String team = "";

        if(p.hasPermission("OM.system.Admin"))
        {
            team = "00000Admin";
        }else if(p.hasPermission("OM.system.mod"))
        {
            team = "00001Mod";
        }else if(p.hasPermission("OM.system.tech"))
        {
            team = "00002Tech";
        }else if(p.hasPermission("OM.system.atech"))
        {
            team = "00003ATech";
        }else if(p.hasPermission("OM.system.Baumeister"))
        {
            team = "00004Baumeister";
        }else if(p.hasPermission("OM.system.Pro"))
        {
            team = "00005Pro";
        }else if(p.hasPermission("OM.system.VIP"))
        {
            team = "00006VIP";
        }else if(p.hasPermission("OM.system.Streamer"))
        {
            team = "00007Streamer";
        }else if(p.hasPermission("OM.system.mem"))
        {
            team = "00008Mem";
        }else {
            team = "00009Gast";
        }
        sb.getTeam(team).addPlayer(p);
        p.setDisplayName(sb.getTeam(team).getPrefix() + p.getName());

        for(Player all : Bukkit.getOnlinePlayers())
        {
            all.setScoreboard(sb);
        }
    }
}

