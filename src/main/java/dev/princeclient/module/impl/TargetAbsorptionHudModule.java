package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetAbsorptionHudModule extends Module {
    public TargetAbsorptionHudModule() {
        super("Target Absorption HUD", "Mostra os coracoes extras de absorcao da entidade mir ada.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof LivingEntity target) || target == client.player) return;
            float absorption = target.getAbsorptionAmount();
            if (absorption <= 0.0f) return;
            String label = String.format("TARGET ABSORPTION: %.1f HP", absorption);
            int width = client.textRenderer.getWidth(label);
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 204;
            context.fill(x - 5, y - 4, x + width + 5, y + 14, 0xCC0D0B14);
            context.fill(x - 5, y - 4, x + width + 5, y - 2, 0xFFFFD45C);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFFFE9A6);
        });
    }
}
