package ru.akaphyan.helper;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import java.util.*;

public final class Cooldowns {
    private final Map<String, Entry> active = new LinkedHashMap<>();
    public record Entry(String id, ItemStack stack, long endTick) {
        public int secondsLeft() { return (int)Math.max(0, (endTick - Objects.requireNonNull(net.minecraft.client.MinecraftClient.getInstance().world).getTime() + 19) / 20); }
    }
    public Collection<Entry> entries() { return List.copyOf(active.values()); }
    public void tick() {
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.world == null) { active.clear(); return; }
        active.values().removeIf(e -> e.endTick() <= client.world.getTime());
    }
    public void start(ItemStack stack, int seconds) {
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.world == null || stack.isEmpty()) return;
        String id = stack.getItem().toString();
        active.put(id, new Entry(id, stack.copy(), client.world.getTime() + seconds * 20L));
    }
    public static int duration(ItemStack s) {
        if (s.isOf(Items.POTION)) return 20;
        if (s.isOf(Items.SUGAR) || s.isOf(Items.ENDER_EYE) || s.isOf(Items.TOTEM_OF_UNDYING) || s.isOf(Items.ENDER_PEARL)) return 60;
        if (s.isOf(Items.ENCHANTED_GOLDEN_APPLE)) return 150;
        if (s.isOf(Items.DRIED_KELP) || s.isOf(Items.FIRE_CHARGE) || s.isOf(Items.WIND_CHARGE)) return 30;
        if (s.isOf(Items.CHORUS_FRUIT)) return 20;
        return 0;
    }
}
