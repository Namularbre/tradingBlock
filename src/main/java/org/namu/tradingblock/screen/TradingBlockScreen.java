package org.namu.tradingblock.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.namu.tradingblock.TradingBlockMod;
import org.namu.tradingblock.menu.TradingBlockMenu;

public class TradingBlockScreen extends AbstractContainerScreen<TradingBlockMenu> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(TradingBlockMod.MODID, "textures/gui/trading_block.png");

    public TradingBlockScreen(TradingBlockMenu menu,
                         Inventory inventory,
                         Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics,
                            float partialTick,
                            int mouseX,
                            int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
    }
}
