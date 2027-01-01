package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Items;

public final class TotemCounterModule extends Module {
    public TotemCounterModule() {
        super("Totem Counter", "Mostra quantos totens voce carrega no inventario.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;

            int count = client.player.getInventory().count(Items.TOTEM_OF_UNDYING);
            String label = "TOTEMS: " + count;
            int width = client.textRenderer.getWidth(label);
            int x = 8;
            int y = client.getWindow().getScaledHeight() - 38;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
