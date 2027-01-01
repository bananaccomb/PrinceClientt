package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class HotbarSlotHudModule extends Module {
    public HotbarSlotHudModule() {
        super("Hotbar Slot HUD", "Mostra o slot selecionado e o item ativo.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;
            int slot = client.player.getInventory().getSelectedSlot() + 1;
            ItemStack stack = client.player.getMainHandStack();
            String item = stack.isEmpty() ? "EMPTY" : stack.getName().getString();
            String label = "HOTBAR " + slot + "/9: " + item;
            int width = client.textRenderer.getWidth(label);
            int x = 8, y = 278;
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0xAA0D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, 0xFFE8E4F0);
        });
    }
}
