package me.zebuin.profeshen.content.blocks.entity;

import me.zebuin.profeshen.content.blocks.AuctionMenu;
import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;
import me.zebuin.profeshen.content.blocks.ShopDecorStoneBlock;
import me.zebuin.profeshen.content.blocks.ShopMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY =
            DeferredRegister.create(Registries.MENU, "profeshen");

    public static final DeferredHolder<MenuType<?>, MenuType<ProfessionBlockMenu>> PROFESSHEN_MENU =
            REGISTRY.register("professhen_menu",
                    () -> new MenuType<>(ProfessionBlockMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static final DeferredHolder<MenuType<?>, MenuType<ShopMenu>> SHOP_MENU =
            REGISTRY.register("shop_menu", () -> new MenuType<>(ShopMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static final DeferredHolder<MenuType<?>, MenuType<AuctionMenu>> AUCTION_MENU =
            REGISTRY.register("auction_menu", () -> new MenuType<>(AuctionMenu::new, FeatureFlags.DEFAULT_FLAGS));
}