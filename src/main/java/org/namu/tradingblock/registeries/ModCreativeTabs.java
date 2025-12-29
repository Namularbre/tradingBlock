package org.namu.tradingblock.registeries;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.namu.tradingblock.TradingBlockMod;

public final class ModCreativeTabs {

    private ModCreativeTabs() {}

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TradingBlockMod.MODID);

    public static final RegistryObject<CreativeModeTab> TRADING_TAB =
            TABS.register("trading_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("tab.tradingblock.trading"))
                            .icon(() -> new ItemStack(ModItems.TRADING_BLOCK_ITEM.get()))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.TRADING_BLOCK_ITEM.get());
                            })
                            .build()
            );

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }
}
