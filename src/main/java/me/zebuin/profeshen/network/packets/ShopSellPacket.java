package me.zebuin.profeshen.network.packets;


import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ShopSellPacket(int shopIndex) implements CustomPacketPayload {
    public static final Type<ShopSellPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("profeshen", "shop_sell"));

    public static final StreamCodec<FriendlyByteBuf, ShopSellPacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> buf.writeInt(packet.shopIndex),
            buf -> new ShopSellPacket(buf.readInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                if (serverPlayer.containerMenu instanceof me.zebuin.profeshen.content.blocks.ShopMenu shopMenu) {
                    shopMenu.sellItem(serverPlayer, shopIndex);
                    // После продажи синхронизируем инвентарь
                    serverPlayer.inventoryMenu.broadcastChanges();
                }
            }
        });
    }
}
