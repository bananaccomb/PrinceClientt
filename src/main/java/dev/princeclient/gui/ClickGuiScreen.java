package dev.princeclient.gui;

import dev.princeclient.module.Module;
import dev.princeclient.module.ModuleCategory;
import dev.princeclient.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 350;

    private final ModuleCategory selectedCategory;

    public ClickGuiScreen() {
        this(ModuleCategory.VISUALS);
    }

    public ClickGuiScreen(ModuleCategory selectedCategory) {
        super(Text.literal("Prince Client"));
        this.selectedCategory = selectedCategory;
    }

    @Override
    protected void init() {
        int panelX = (this.width - PANEL_WIDTH) / 2;
        int panelY = (this.height - PANEL_HEIGHT) / 2;

        ModuleCategory[] categories = ModuleCategory.values();
        for (int i = 0; i < categories.length; i++) {
            ModuleCategory category = categories[i];
            int y = panelY + 58 + i * 32;
            String label = category == selectedCategory
                    ? "» " + category.getDisplayName()
                    : category.getDisplayName();

            addDrawableChild(ButtonWidget.builder(Text.literal(label), button ->
                    this.client.setScreen(new ClickGuiScreen(category)))
                    .dimensions(panelX + 14, y, 126, 25)
                    .build());
        }

        ModuleManager manager = dev.princeclient.PrinceClient.MODULES;
        if (manager == null) {
            return;
        }

        List<Module> modules = manager.getModules(selectedCategory);
        int moduleX = panelX + 154;
        int moduleY = panelY + 66;

        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            int column = i % 2;
            int row = i / 2;
            int x = moduleX + column * 170;
            int y = moduleY + row * 31;

            addDrawableChild(ButtonWidget.builder(moduleLabel(module), button -> {
                module.toggle();
                button.setMessage(moduleLabel(module));
            }).dimensions(x, y, 162, 25).build());
        }
    }

    private Text moduleLabel(Module module) {
        return Text.literal((module.isEnabled() ? "§a[ON] " : "§7[OFF] ")
                + module.getName());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xB8000000);

        int x = (this.width - PANEL_WIDTH) / 2;
        int y = (this.height - PANEL_HEIGHT) / 2;

        context.fill(x, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, 0xFF101018);
        context.fill(x, y, x + PANEL_WIDTH, y + 3, 0xFF9B4DFF);
        context.fill(x + 150, y + 48, x + 151, y + PANEL_HEIGHT - 14, 0xFF343040);

        context.drawTextWithShadow(this.textRenderer, "PRINCE CLIENT",
                x + 16, y + 17, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer,
                selectedCategory.getDisplayName().toUpperCase(),
                x + 158, y + 17, 0xFFB77AFF);
        context.drawTextWithShadow(this.textRenderer,
                "Right Shift  |  ESC para fechar",
                x + 16, y + PANEL_HEIGHT - 20, 0xFF888888);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
