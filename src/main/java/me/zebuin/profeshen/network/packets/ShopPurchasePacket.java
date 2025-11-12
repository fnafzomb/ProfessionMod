package me.zebuin.profeshen.network.packets;

import com.mojang.datafixers.types.Type;
import me.zebuin.profeshen.content.blocks.ShopMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ShopPurchasePacket(int shopIndex) implements CustomPacketPayload {
    public static final Type<ShopPurchasePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("profeshen", "shop_purchase"));

    public static final StreamCodec<FriendlyByteBuf, ShopPurchasePacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> buf.writeInt(packet.shopIndex),
            buf -> new ShopPurchasePacket(buf.readInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                if (serverPlayer.containerMenu instanceof ShopMenu shopMenu) {
                    shopMenu.sellItem(serverPlayer, shopIndex);
                }
            }
        });
    }
}