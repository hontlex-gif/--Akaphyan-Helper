package ru.akaphyan.helper;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public final class ModConfig {
    public boolean enabled = true, cooldownHud = true, trapPreview = true;
    public boolean showWalls = true, showFloor = true, showCeiling = true, outlines = true;
    public boolean showMarkArrow = true, showMarkDistance = true, showMarkName = true;
    public boolean dragonTrap = false;
    public float alpha = 0.22f;
    public int hudX = 12, hudY = 30, hudScale = 100;
    public int markSeconds = 60;
    public String trapKeyword = "трапка";

    private Path path() {
        return net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir().resolve("akaphyan-helper.properties");
    }
    public void load() {
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(path())) {
            p.load(r);
            cooldownHud = Boolean.parseBoolean(p.getProperty("cooldownHud", "true"));
            trapPreview = Boolean.parseBoolean(p.getProperty("trapPreview", "true"));
            dragonTrap = Boolean.parseBoolean(p.getProperty("dragonTrap", "false"));
            showMarkArrow = Boolean.parseBoolean(p.getProperty("showMarkArrow", "true"));
            markSeconds = Math.max(5, Math.min(3600, Integer.parseInt(p.getProperty("markSeconds", "60"))));
            hudX = Integer.parseInt(p.getProperty("hudX", "12"));
            hudY = Integer.parseInt(p.getProperty("hudY", "30"));
        } catch (Exception ignored) {}
    }
    public void save() {
        Properties p = new Properties();
        p.setProperty("cooldownHud", Boolean.toString(cooldownHud));
        p.setProperty("trapPreview", Boolean.toString(trapPreview));
        p.setProperty("dragonTrap", Boolean.toString(dragonTrap));
        p.setProperty("showMarkArrow", Boolean.toString(showMarkArrow));
        p.setProperty("markSeconds", Integer.toString(markSeconds));
        p.setProperty("hudX", Integer.toString(hudX));
        p.setProperty("hudY", Integer.toString(hudY));
        try (Writer w = Files.newBufferedWriter(path())) { p.store(w, "Akaphyan.helper settings"); }
        catch (IOException e) { e.printStackTrace(); }
    }
}
