package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public final class ArrowCounterHudModule extends Module {
    public ArrowCounterHudModule() {
        super("Arrow Counter", "Conta as flechas no inventario e na mao secundaria.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            int count = client.player.getInventory().count(Items.ARROW)
                    + (client.player.getOffHandStack().isOf(Items.ARROW) ? client.player.getOffHandStack().getCount() : 0);
            String label = "ARROWS: " + count;
            int x = 8, y = 44;
            int width = client.textRenderer.getWidth(label);
            context.fill(x - 4, y - 4, x + width + 4, y + 14, 0x990D0B14);
            context.fill(x - 4, y - 4, x + width + 4, y - 2, 0xFF9B55FF);
            context.drawTextWithShadow(client.textRenderer, label, x, y, count == 0 ? 0xFFFF7777 : 0xFFE8E4F0);
        });
    }
}
