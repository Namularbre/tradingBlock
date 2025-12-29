package org.namu.tradingblock.registeries;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.namu.tradingblock.TradingBlockMod;
import org.namu.tradingblock.blockentity.TradingBlockEntity;

public class ModBlockEntities {
    private ModBlockEntities() {}

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TradingBlockMod.MODID);

    public static final RegistryObject<BlockEntityType<TradingBlockEntity>> TRADING_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("trading_block_entity",
                    () -> BlockEntityType.Builder.of(TradingBlockEntity::new, ModBlocks.TRADING_BLOCK.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
