package org.namu.tradingblock;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

/**
 * Configuration Forge du mod.
 * Les options seront ajoutées ultérieurement.
 */
@Mod.EventBusSubscriber(modid = TradingBlockMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class Config {

    private Config() {}

    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    /*
     * Déclare ici les futures options de configuration
     *
     * Exemple :
     * public static final ForgeConfigSpec.IntValue MAX_TRADES =
     *     BUILDER.defineInRange("maxTrades", 5, 1, 64);
     */

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        // Synchronisation des valeurs de config
        // À remplir lorsque des options seront ajoutées
    }
}
