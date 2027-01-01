package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class OffhandHudModule extends Module {
    public OffhandHudModule() {
        super("Offhand HUD", "Mostra o item equipado na mao secundaria e sua quantidade.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            ItemStack stack = client.player.getOffHandStack();
            if (stack.isEmpty()) return;
            String label = "OFFHAND: " + stack.getName().getString() + " x" + stack.getCount();
            int width = client.textRenderer.getWidth(label);
            int x = client.getWindow().getScaledWidth() - width - 12;
            int y = client.getWindow().getScaledHeight() - 34;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
