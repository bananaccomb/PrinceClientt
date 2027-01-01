package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

public final class CompassHudModule extends Module {
    public CompassHudModule() {
        super("Compass HUD", "Mostra uma bussola compacta com direcao e angulo de visao.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            float yaw = MathHelper.wrapDegrees(client.player.getYaw());
            float pitch = MathHelper.clamp(client.player.getPitch(), -90.0f, 90.0f);
            String direction = cardinal(yaw);
            String heading = String.format("%03d°", Math.round(MathHelper.wrapDegrees(yaw) + 360.0f) % 360);
            String pitchText = String.format("PITCH %.0f°", pitch);

            int width = 150;
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = 8;
            context.fill(x, y, x + width, y + 32, 0xCC0D0B14);
            context.fill(x, y, x + width, y + 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, "N       E       S       W", x + 22, y + 6, 0xFFB77AFF);
            context.drawTextWithShadow(client.textRenderer, direction + "  " + heading + "  " + pitchText,
                    x + 8, y + 19, 0xFFE8E4F0);
        });
    }

    private String cardinal(float yaw) {
        int index = Math.floorMod(Math.round(yaw / 45.0f), 8);
        return switch (index) {
            case 0 -> "S";
            case 1 -> "SW";
            case 2 -> "W";
            case 3 -> "NW";
            case 4 -> "N";
            case 5 -> "NE";
            case 6 -> "E";
            default -> "SE";
        };
    }
}
