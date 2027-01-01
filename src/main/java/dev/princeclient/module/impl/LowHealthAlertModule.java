package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class LowHealthAlertModule extends Module {
    public LowHealthAlertModule() {
        super("Low Health Alert", "Exibe um alerta visual quando sua vida estiver baixa.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            float health = client.player.getHealth();
            if (health > 8.0f || client.player.isCreative() || client.player.isSpectator()) return;

            String title = "LOW HEALTH";
            String value = String.format("%.1f / %.0f HP", health, client.player.getMaxHealth());
            int width = Math.max(client.textRenderer.getWidth(title), client.textRenderer.getWidth(value));
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 34;

            int pulse = (int) (Math.sin(client.world.getTime() * 0.25) * 35.0);
            int red = 190 + Math.max(0, pulse);
            int accent = (red << 16) | 0x55AFFF;
            context.fill(x - 8, y - 6, x + width + 8, y + 29, 0xCC12080D);
            context.fill(x - 8, y - 6, x + width + 8, y - 4, 0xFF000000 | accent);
            context.drawTextWithShadow(client.textRenderer, title, x, y, 0xFFFF6B86);
            context.drawTextWithShadow(client.textRenderer, value, x, y + 13, 0xFFF4EAF0);
        });
    }
}
