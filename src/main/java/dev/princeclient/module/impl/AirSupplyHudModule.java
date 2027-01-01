package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class AirSupplyHudModule extends Module {
    public AirSupplyHudModule() {
        super("Air Supply HUD", "Mostra o oxigenio restante enquanto estiver debaixo d'agua.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.player.getAir() >= client.player.getMaxAir()) return;
            int air = client.player.getAir();
            int max = client.player.getMaxAir();
            int percent = Math.round(air * 100.0f / max);
            String label = "AIR: " + percent + "%";
            int x = 8, y = client.getWindow().getScaledHeight() - 78;
            int width = Math.max(84, client.textRenderer.getWidth(label) + 8);
            context.fill(x - 4, y - 4, x + width, y + 20, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, percent <= 25 ? 0xFFFF7777 : 0xFFE8E4F0);
            context.fill(x, y + 13, x + width - 8, y + 16, 0xFF393143);
            context.fill(x, y + 13, x + (width - 8) * air / max, y + 16, percent <= 25 ? 0xFFFF6262 : 0xFFB77AFF);
        });
    }
}
