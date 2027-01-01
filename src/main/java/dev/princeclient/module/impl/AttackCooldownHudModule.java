package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class AttackCooldownHudModule extends Module {
    public AttackCooldownHudModule() {
        super("Attack Cooldown HUD", "Mostra visualmente a recarga do ataque principal.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden) return;
            float cooldown = client.player.getAttackCooldownProgress(0.0f);
            int percent = Math.round(cooldown * 100.0f);
            int width = 92;
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 48;
            context.fill(x, y, x + width, y + 12, 0xCC0D0B14);
            context.fill(x, y, x + width, y + 2, 0xFF4B3B5E);
            context.fill(x, y, x + Math.round(width * cooldown), y + 2, 0xFFB77AFF);
            String label = "ATTACK " + percent + "%";
            int textX = x + (width - client.textRenderer.getWidth(label)) / 2;
            context.drawTextWithShadow(client.textRenderer, label, textX, y + 3, 0xFFE8E4F0);
        });
    }
}
