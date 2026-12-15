package com.workshopcraft.simplegolems.client;

import com.workshopcraft.simplegolems.SimpleGolems;
import com.workshopcraft.simplegolems.item.GolemProgram;
import com.workshopcraft.simplegolems.item.ProgramCardItem;
import com.workshopcraft.simplegolems.menu.ProgrammerMenu;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
//? if >=26.4 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
*///?} else if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}

public class ProgrammerScreen extends AbstractContainerScreen<ProgrammerMenu> {
    private static final Identifier TEXTURE = SimpleGolems.id("textures/gui/programmer.png");

    public ProgrammerScreen(ProgrammerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    private Button job;
    private final Button[] settings = new Button[GolemProgram.OPTIONS];
    private GolemProgram.Kind shown;
    private final int[] shownValues = new int[GolemProgram.OPTIONS];

    @Override
    protected void init() {
        super.init();
        shown = null;
        // Clear over the card slot, Copy over the slot it copies to, the job and its settings on the screen panel
        addRenderableWidget(button("clear", ProgrammerMenu.BTN_CLEAR, 8, 14));
        addRenderableWidget(button("copy", ProgrammerMenu.BTN_COPY, 8, 40));
        job = addRenderableWidget(Button.builder(Component.empty(), b -> click(ProgrammerMenu.BTN_JOB))
                .bounds(leftPos + 121, topPos + 17, 51, 12).build());
        for (int i = 0; i < settings.length; i++) {
            int id = ProgrammerMenu.BTN_OPTION + i;
            settings[i] = addRenderableWidget(Button.builder(Component.empty(), b -> click(id))
                    .bounds(leftPos + 121, topPos + 30 + i * 13, 51, 12).build());
        }
        refresh();
    }

    private Button button(String key, int id, int x, int y) {
        return Button.builder(Component.translatable("gui.simplegolems.programmer." + key), b -> click(id))
                .tooltip(Tooltip.create(Component.translatable("gui.simplegolems.programmer." + key + ".tip")))
                .bounds(leftPos + x, topPos + y, 44, 12).build();
    }

    private void click(int id) {
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, id);
    }

    // labels follow the synced job and settings; tooltips are only rebuilt when they change
    private void refresh() {
        GolemProgram.Kind kind = menu.kind();
        boolean changed = kind != shown;
        for (int i = 0; i < settings.length; i++) changed |= menu.option(i) != shownValues[i];
        if (!changed) return;
        shown = kind;
        job.setMessage(Component.translatable("program.simplegolems.kind." + kind.getSerializedName()));
        job.setTooltip(Tooltip.create(Component.translatable("program.simplegolems.help." + kind.getSerializedName())));
        for (int i = 0; i < settings.length; i++) {
            shownValues[i] = menu.option(i);
            Button b = settings[i];
            //? if >=26.4 {
            /*b.setVisible(i < kind.settings().size());
            if (!b.isVisible()) continue;*/
            //?} else {
            b.visible = i < kind.settings().size();
            if (!b.visible) continue;
            //?}
            Component value = ProgramCardItem.valueName(kind, i, menu.option(i));
            b.setMessage(value);
            b.setTooltip(Tooltip.create(Component.translatable("%s: %s", ProgramCardItem.settingName(kind, i), value)));
        }
    }

    private Component route() {
        return Component.translatable("gui.simplegolems.programmer.route", menu.routeSize());
    }

    private static final int LABEL = 0xFFF2E2D2;

    //? if >=26.4 {
    /*@Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        refresh();
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics) {
    *///?} else if >=26.1 {
    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        refresh();
        super.extractBackground(graphics, mouseX, mouseY, a);
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int xm, int ym) {
    //?}
    //? if >=26.1 {
        graphics.text(font, title, titleLabelX, titleLabelY, LABEL, false);
        graphics.text(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, LABEL, false);
        if (menu.kind() == GolemProgram.Kind.GUARD) graphics.text(font, route(), 125, 45, LABEL, false);
    }
    //?} else {
    /*@Override
    protected void renderBg(GuiGraphics graphics, float a, int mouseX, int mouseY) {
        refresh();
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int xm, int ym) {
        graphics.drawString(font, title, titleLabelX, titleLabelY, LABEL, false);
        graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, LABEL, false);
        if (menu.kind() == GolemProgram.Kind.GUARD) graphics.drawString(font, route(), 125, 45, LABEL, false);
    }
    *///?}
}
