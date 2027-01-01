package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetHealthBarModule extends Module {
    public TargetHealthBarModule() {
        super("Target Health Bar", "Exibe uma barra de vida da entidade apontada.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden
                    || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof LivingEntity target) || target == client.player) return;
            int width = 110;
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 78;
            float ratio = Math.max(0.0f, Math.min(1.0f, target.getHealth() / target.getMaxHealth()));
            context.fill(x, y, x + width, y + 7, 0xCC0D0B14);
            context.fill(x + 1, y + 1, x + width - 1, y + 6, 0xFF392B3D);
            int fill = Math.round((width - 2) * ratio);
            if (fill > 0) context.fill(x + 1, y + 1, x + 1 + fill, y + 6, ratio <= 0.3f ? 0xFFFF536B : 0xFFB77AFF);
            String label = String.format("%.1f / %.1f HP", target.getHealth(), target.getMaxHealth());
            int textX = (client.getWindow().getScaledWidth() - client.textRenderer.getWidth(label)) / 2;
            context.drawTextWithShadow(client.textRenderer, label, textX, y + 9, 0xFFE8E4F0);
        });
    }
}
