package me.zebuin.profeshen.client;

import me.zebuin.profeshen.client.screen.AuctionGui;
import me.zebuin.profeshen.client.screen.ProfessionBlockScreen;
import me.zebuin.profeshen.client.screen.ShopScreen;
import me.zebuin.profeshen.content.blocks.ShopMenu;
import me.zebuin.profeshen.content.blocks.entity.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientRegistration {

    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.PROFESSHEN_MENU.get(), ProfessionBlockScreen::new);
    }
    @SubscribeEvent
    public static void onRegisterScreens2(RegisterMenuScreensEvent event){
        event.register(ModMenus.SHOP_MENU.get(), ShopScreen::new);
    }
    @SubscribeEvent
    public static void onRegisterScreen3(RegisterMenuScreensEvent event){
        event.register(ModMenus.AUCTION_MENU.get(), AuctionGui::new);
    }
}