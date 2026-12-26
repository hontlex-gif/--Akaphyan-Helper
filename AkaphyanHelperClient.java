package ru.akaphyan.helper;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class AkaphyanHelperClient implements ClientModInitializer {
    public static KeyBinding openGuiKey;
    public static final Cooldowns COOLDOWNS = new Cooldowns();
    public static final ModConfig CONFIG = new ModConfig();

    @Override public void onInitializeClient() {
        CONFIG.load();
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.akaphyan_helper.open_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_O,
            KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new HelperScreen());
            }
            COOLDOWNS.tick();
        });
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !CONFIG.cooldownHud || COOLDOWNS.entries().isEmpty()) return;
            int x = CONFIG.hudX, y = CONFIG.hudY;
            for (Cooldowns.Entry e : COOLDOWNS.entries()) {
                drawContext.drawItem(e.stack(), x, y);
                drawContext.drawText(client.textRenderer, Integer.toString(e.secondsLeft()),
                    x + 20, y + 6, 0xFFFFFFFF, true);
                y += 20;
            }
        });
    }
}
