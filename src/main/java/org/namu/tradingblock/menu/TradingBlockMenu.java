package org.namu.tradingblock.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.namu.tradingblock.blockentity.TradingBlockEntity;
import org.namu.tradingblock.registeries.ModMenus;

public class TradingBlockMenu extends AbstractContainerMenu {
    private final TradingBlockEntity blockEntity;

    public TradingBlockMenu(int id,
                              Inventory inventory,
                              TradingBlockEntity tradingBlockEntity) {
        super(ModMenus.TRADING_BLOCK_MENU.get(), id);
        this.blockEntity = tradingBlockEntity;

        addPlayerHotbar(inventory);
        addPlayerInventory(inventory);
    }

    private void addPlayerInventory(Inventory inventory) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(inventory,
                        col + row * 9 + 9,
                        8 + col * 18,
                        84 + row * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inventory) {
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inventory,
                    col,
                    8 + col * 18,
                    142));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player p_38941_, int p_38942_) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(
                ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()),
                player,
                blockEntity.getBlockState().getBlock()
        );
    }
}
