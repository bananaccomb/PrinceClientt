package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetHeldItemHudModule extends Module {
    public TargetHeldItemHudModule() {
        super("Target Held Items", "Mostra os itens nas maos do jogador mirado.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || !(client.crosshairTarget instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof PlayerEntity target) || target == client.player) return;
            ItemStack main = target.getMainHandStack();
            ItemStack off = target.getOffHandStack();
            String line1 = "MAIN: " + (main.isEmpty() ? "EMPTY" : main.getName().getString());
            String line2 = "OFF: " + (off.isEmpty() ? "EMPTY" : off.getName().getString());
            int width = Math.max(client.textRenderer.getWidth(line1), client.textRenderer.getWidth(line2));
            int x = (client.getWindow().getScaledWidth() - width) / 2;
            int y = client.getWindow().getScaledHeight() / 2 + 164;
            context.fill(x - 6, y - 4, x + width + 6, y + 28, 0xCC0D0B14);
            context.fill(x - 6, y - 4, x + width + 6, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, line1, x, y + 2, 0xFFE8E4F0);
            context.drawTextWithShadow(client.textRenderer, line2, x, y + 14, 0xFFB77AFF);
        });
    }
}
