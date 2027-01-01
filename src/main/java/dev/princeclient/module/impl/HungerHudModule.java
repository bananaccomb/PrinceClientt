package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class HungerHudModule extends Module {
    public HungerHudModule() {
        super("Hunger HUD", "Mostra fome e saturacao atuais.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int food = client.player.getHungerManager().getFoodLevel();
            float saturation = client.player.getHungerManager().getSaturationLevel();
            String label = String.format("FOOD: %d/20  SAT: %.1f", food, saturation);
            int width = client.textRenderer.getWidth(label);
            int x = 8;
            int y = 80;
            int color = food <= 6 ? 0xFFFF7777 : 0xFFE8E4F0;

            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, color);
        });
    }
}
