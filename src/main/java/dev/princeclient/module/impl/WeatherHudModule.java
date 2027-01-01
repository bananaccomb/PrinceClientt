package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class WeatherHudModule extends Module {
    public WeatherHudModule() {
        super("Weather HUD", "Mostra as condicoes climaticas do mundo atual.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            String weather = client.world.isThundering() ? "THUNDERSTORM"
                    : client.world.isRaining() ? "RAINING" : "CLEAR";
            String label = "WEATHER: " + weather;
            int width = client.textRenderer.getWidth(label);
            int x = client.getWindow().getScaledWidth() - width - 12;
            int y = 28;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            int color = weather.equals("THUNDERSTORM") || weather.equals("RAINING") ? 0xFF9FCBFF : 0xFFE8E4F0;
            context.drawTextWithShadow(client.textRenderer, label, x, y, color);
        });
    }
}
