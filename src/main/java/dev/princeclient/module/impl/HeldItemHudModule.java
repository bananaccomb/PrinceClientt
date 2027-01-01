package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

public final class HeldItemHudModule extends Module {
    public HeldItemHudModule() {
        super("Held Item HUD", "Mostra o item da mao principal e sua durabilidade.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            ItemStack stack = client.player.getMainHandStack();
            if (stack.isEmpty()) return;

            String name = stack.getName().getString();
            String detail = "x" + stack.getCount();
            if (stack.isDamageable()) {
                int remaining = stack.getMaxDamage() - stack.getDamage();
                int percent = Math.round(remaining * 100.0f / stack.getMaxDamage());
                detail += "  " + percent + "%";
            }

            int width = Math.max(client.textRenderer.getWidth(name), client.textRenderer.getWidth(detail));
            int x = client.getWindow().getScaledWidth() / 2 + 12;
            int y = client.getWindow().getScaledHeight() - 42;
            context.fill(x - 4, y - 4, x + width + 4, y + 25, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, name, x, y, 0xFFE8E4F0);
            context.drawTextWithShadow(client.textRenderer, detail, x, y + 12, 0xFFC58AFF);
        });
    }
}
