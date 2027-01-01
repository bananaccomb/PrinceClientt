package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class DamageFlashModule extends Module {
    public DamageFlashModule() {
        super("Damage Flash", "Adiciona um flash vermelho nas bordas da tela ao receber dano.", ModuleCategory.VISUALS);

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int hurtTime = client.player.hurtTime;
            if (hurtTime <= 0) return;

            int alpha = Math.min(105, hurtTime * 11);
            int color = (alpha << 24) | 0x00E52B50;
            int width = client.getWindow().getScaledWidth();
            int height = client.getWindow().getScaledHeight();
            int edge = Math.max(12, Math.min(width, height) / 9);

            // Four translucent bands keep the center clear for PvP.
            context.fill(0, 0, width, edge, color);
            context.fill(0, height - edge, width, height, color);
            context.fill(0, edge, edge, height - edge, color);
            context.fill(width - edge, edge, width, height - edge, color);
        });
    }
}
