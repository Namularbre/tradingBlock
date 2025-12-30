package org.namu.tradingblock.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraft.client.gui.screens.MenuScreens;
import org.namu.tradingblock.TradingBlockMod;
import org.namu.tradingblock.screen.TradingBlockScreen;
import org.namu.tradingblock.registeries.ModMenus;

@Mod.EventBusSubscriber(modid = TradingBlockMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(
                    ModMenus.TRADING_BLOCK_MENU.get(),
                    TradingBlockScreen::new
            );
        });
    }
}
