package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class InventoryUsageHudModule extends Module {
    public InventoryUsageHudModule() {
        super("Inventory Usage", "Mostra quantos slots do inventario principal estao ocupados.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            long occupied = client.player.getInventory().main.stream().filter(stack -> !stack.isEmpty()).count();
            int total = client.player.getInventory().main.size();
            String label = "INVENTORY: " + occupied + "/" + total + " SLOTS";
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 322;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y,
                    occupied >= total - 3 ? 0xFFFF647C : 0xFFE8E4F0);
        });
    }
}
