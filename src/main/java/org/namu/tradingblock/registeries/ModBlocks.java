package org.namu.tradingblock.registeries;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.namu.tradingblock.TradingBlockMod;
import org.namu.tradingblock.block.TradingBlock;

public class ModBlocks {
    private ModBlocks() {}

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TradingBlockMod.MODID);

    public static final RegistryObject<Block> TRADING_BLOCK =
            BLOCKS.register("trading_block", TradingBlock::new);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
