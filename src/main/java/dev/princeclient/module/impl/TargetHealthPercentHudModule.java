package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetHealthPercentHudModule extends Module {
    public TargetHealthPercentHudModule() {
        super("Target Health Percent", "Mostra a porcentagem de vida da entidade sob a mira.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof LivingEntity target) || target == client.player) return;
            float ratio = target.getMaxHealth() <= 0 ? 0 : target.getHealth() / target.getMaxHealth();
            int percent = Math.round(Math.max(0, Math.min(1, ratio)) * 100);
            String label = "TARGET HP: " + percent + "%";
            int width = client.textRenderer.getWidth(label);
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 226;
            context.fill(x - 5, y - 4, x + width + 5, y + 14, 0xCC0D0B14);
            context.fill(x - 5, y - 4, x + width + 5, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, ratio <= 0.3f ? 0xFFFF647C : 0xFFE8E4F0);
        });
    }
}
