package dev.newindustrial;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.network.chat.Component;

@javax.annotation.ParametersAreNonnullByDefault
@net.minecraft.MethodsReturnNonnullByDefault
final class MachineScreen extends AbstractContainerScreen<MachineMenu> {
    MachineScreen(MachineMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title); imageHeight = 228; inventoryLabelY = 134;
    }
    @Override protected void renderBg(GuiGraphics g, float partial, int mouseX, int mouseY) {
        int x = leftPos, y = topPos;
        g.fill(x - 146, y, x - 2, y + 100, 0xffc6c6c6);
        g.drawString(font, "Входные предметы", x - 140, y + 5, 0x404040, false);
        for (int i = 0; i < 3; i++) {
            g.drawWordWrap(font, Component.literal((i + 1) + ". " + inputs()[i]), x - 140, y + 24 + i * 24, 132, 0x404040);
        }
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xffc6c6c6);
        for (int i = 0; i < 3; i++) g.drawString(font, Integer.toString(i + 1), x + 14, y + 30 + i * 24, 0x404040, false);
        g.drawString(font, "Вход", x + 16, y + 16, 0x404040, false);
        g.drawString(font, "Выход", x + 126, y + 16, 0x404040, false);
        for (var slot : menu.slots) {
            g.fill(x + slot.x - 1, y + slot.y - 1, x + slot.x + 17, y + slot.y + 17, 0xff373737);
            g.fill(x + slot.x, y + slot.y, x + slot.x + 16, y + slot.y + 16, 0xff8b8b8b);
        }
        g.drawString(font, ">", x + 103, y + 51, 0x404040, false);
        g.drawString(font, "RPM: " + menu.value(4), x + 51, y + 28, 0x404040, false);
        g.drawString(font, "Вода: " + menu.value(0), x + 51, y + 83, 0x404040, false);
        g.drawString(font, "Тепло: " + menu.value(2) + "/160", x + 8, y + 101, 0x404040, false);
        g.drawString(font, (menu.value(6) == 1 ? "Сплав: " : "Железо: ") + menu.value(1) + " mB", x + 8, y + 112, 0x404040, false);
        g.drawString(font, "Уголь: " + menu.value(3) + " | Горение: " + menu.value(5), x + 8, y + 123, 0x404040, false);
    }
    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float partial) {
        super.render(g, mouseX, mouseY, partial); renderTooltip(g, mouseX, mouseY);
        for (int i = 0; i < 3; i++) {
            var slot = menu.slots.get(i);
            if (!slot.hasItem() && mouseX >= leftPos + slot.x && mouseX < leftPos + slot.x + 16
                    && mouseY >= topPos + slot.y && mouseY < topPos + slot.y + 16)
                g.renderTooltip(font, Component.literal(inputs()[i]), mouseX, mouseY);
        }
    }
    private String[] inputs() {
        var block = menu.machine.getBlockState().getBlock();
        if (block == TestMachines.WASHER.get()) return new String[]{"Сырой / дроблёный гематит", "Ведро воды", "Не используется"};
        if (block == TestMachines.CUTTER.get()) return new String[]{"Камень (не булыжник)", "Не используется", "Не используется"};
        if (block == TestMachines.PRESS.get()) return new String[]{"Песок", "Каменный шаблон слитка", "Не используется"};
        if (block == TestMachines.CRUSHER.get()) return new String[]{"Сырой гематит / андезит", "Не используется", "Не используется"};
        if (block == TestMachines.SMELTER.get()) return new String[]{"Промытый гематит / дроблёный андезит", "Уголь / древесный уголь", "Обожжённая песчаная форма"};
        return new String[]{"Не используется", "Не используется", "Не используется"};
    }
}
