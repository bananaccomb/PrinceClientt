package dev.princeclient.module.impl;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import java.util.List;

public final class ArmorDisplayHudModule extends Module {
    public ArmorDisplayHudModule() {
        super("Armor Display", "Renderiza os icones da armadura equipada e seus indicadores de durabilidade.", ModuleCategory.RENDER);
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            if (!isEnabled()) return;
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;
            List<ItemStack> armor = client.player.getInventory().armor;
            int center = client.getWindow().getScaledWidth() / 2;
            int y = client.getWindow().getScaledHeight() - 58;
            for (int i = 0; i < 4; i++) {
                ItemStack stack = armor.get(3 - i);
                int x = center - 36 + i * 18;
                context.fill(x - 2, y - 2, x + 18, y + 18, 0xAA0D0B14);
                if (!stack.isEmpty()) {
                    context.drawItem(stack, x, y);
                    context.drawItemBar(stack, x, y);
                }
            }
        });
    }
}
