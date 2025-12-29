package org.namu.tradingblock.registeries;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.namu.tradingblock.TradingBlockMod;

public class ModItems {
    private ModItems() {}

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TradingBlockMod.MODID);

    public static final RegistryObject<Item> TRADING_BLOCK_ITEM = ITEMS.register("trading_block",
            () -> new BlockItem(ModBlocks.TRADING_BLOCK.get(), new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
