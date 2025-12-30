package org.namu.tradingblock.registeries;

import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.namu.tradingblock.TradingBlockMod;
import org.namu.tradingblock.blockentity.TradingBlockEntity;
import org.namu.tradingblock.menu.TradingBlockMenu;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, TradingBlockMod.MODID);

    public static final RegistryObject<MenuType<TradingBlockMenu>> TRADING_BLOCK_MENU =
            MENUS.register("trading_block_menu",
                    () -> IForgeMenuType.create(
                            (windowId, inv, data) -> {
                                BlockPos pos = data.readBlockPos();
                                Level level = inv.player.level();
                                BlockEntity be = level.getBlockEntity(pos);

                                if (be instanceof TradingBlockEntity tradingBE) {
                                    return new TradingBlockMenu(windowId, inv, tradingBE);
                                }

                                return null;
                            }
                    ));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
