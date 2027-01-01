package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class KeystrokesHudModule extends Module {
    public KeystrokesHudModule() {
        super("Keystrokes", "Exibe WASD, pulo e sprint na tela.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            render(context, client);
        });
    }

    private void render(DrawContext context, MinecraftClient client) {
        int x = 8;
        int y = 66;
        drawKey(context, client, "W", x + 22, y, client.options.forwardKey.isPressed());
        drawKey(context, client, "A", x, y + 22, client.options.leftKey.isPressed());
        drawKey(context, client, "S", x + 22, y + 22, client.options.backKey.isPressed());
        drawKey(context, client, "D", x + 44, y + 22, client.options.rightKey.isPressed());
        drawKey(context, client, "JUMP", x, y + 44, client.options.jumpKey.isPressed(), 66);
        drawKey(context, client, "SPRINT", x, y + 66, client.options.sprintKey.isPressed(), 66);
    }

    private void drawKey(DrawContext context, MinecraftClient client, String label,
                         int x, int y, boolean pressed) {
        drawKey(context, client, label, x, y, pressed, 20);
    }

    private void drawKey(DrawContext context, MinecraftClient client, String label,
                         int x, int y, boolean pressed, int width) {
        int background = pressed ? 0xFF7540B5 : 0xCC17131F;
        context.fill(x, y, x + width, y + 19, background);
        context.fill(x, y, x + width, y + 1, 0xFF9B55FF);
        int textWidth = client.textRenderer.getWidth(label);
        context.drawTextWithShadow(client.textRenderer, label,
                x + (width - textWidth) / 2, y + 5, 0xFFFFFFFF);
    }
}
