package org.namu.tradingblock.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.namu.tradingblock.menu.TradingBlockMenu;
import org.namu.tradingblock.registeries.ModBlockEntities;

import javax.annotation.Nullable;

public class TradingBlockEntity extends BlockEntity implements MenuProvider {

    public TradingBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TRADING_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("screen.tradingblock.menu");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id,
                                            Inventory inventory,
                                            Player player) {
        return new TradingBlockMenu(id, inventory, this);
    }
}
