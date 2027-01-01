package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.List;

public final class PlayerStateHudModule extends Module {
    public PlayerStateHudModule() {
        super("Player State HUD", "Mostra estados atuais do jogador: sprint, sneak, agua e voo.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            List<String> states = new ArrayList<>();
            if (client.player.isSprinting()) states.add("SPRINT");
            if (client.player.isSneaking()) states.add("SNEAK");
            if (client.player.isSwimming()) states.add("SWIM");
            if (client.player.isTouchingWater()) states.add("WATER");
            if (client.player.isFallFlying()) states.add("ELYTRA");
            if (client.player.isOnGround()) states.add("GROUND");
            if (states.isEmpty()) states.add("IDLE");
            String label = "STATE: " + String.join(" | ", states);
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 102;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
