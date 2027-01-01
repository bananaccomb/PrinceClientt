package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class ExperienceHudModule extends Module {
    public ExperienceHudModule() {
        super("Experience HUD", "Mostra nivel e progresso da barra de experiencia.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int level = client.player.experienceLevel;
            float progress = client.player.experienceProgress;
            String label = "LEVEL " + level + "  " + Math.round(progress * 100.0f) + "%";
            int width = Math.max(112, client.textRenderer.getWidth(label));
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() - 54;

            context.fill(x - 5, y - 5, x + width + 5, y + 22, 0xCC0D0B14);
            context.fill(x - 5, y - 5, x + width + 5, y - 3, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
            int barY = y + 13;
            context.fill(x, barY, x + width, barY + 4, 0xFF34283F);
            context.fill(x, barY, x + Math.round(width * Math.max(0.0f, Math.min(1.0f, progress))), barY + 4, 0xFFB56CFF);
        });
    }
}
