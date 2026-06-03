package com.league.leaguemod.items;

import com.league.leaguemod.items.advanced.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsRegister {

    private static final String MODID = "leaguemod";
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<Item> DRAVEN_S_AXE = ITEMS.register("draven_s_axe", ()->new DravenSAxe(new Properties().stacksTo(2)));

    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);


    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> LEAGUE_TAB = CREATIVE_MODE_TABS.register("league_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.leaguemod")) 
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> DRAVEN_S_AXE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(DRAVEN_S_AXE.get()); 
            }).build());


    public void register(IEventBus modEventBus){
        ITEMS.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
