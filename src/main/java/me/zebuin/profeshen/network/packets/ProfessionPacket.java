package me.zebuin.profeshen.network.packets;

import me.zebuin.profeshen.client.ProfessionSaveData;
import me.zebuin.profeshen.content.blocks.entity.ProfessionDataManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;


public record ProfessionPacket(String professionId) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("profeshen", "profession_select");
    public static final Type<ProfessionPacket> TYPE = new Type<>(ID);
    public static final StreamCodec<FriendlyByteBuf, ProfessionPacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> buf.writeUtf(packet.professionId),
            buf -> new ProfessionPacket(buf.readUtf())
    );


    public static ProfessionPacket read(FriendlyByteBuf buf) {
        return new ProfessionPacket(buf.readUtf());
    }


    public static void write(FriendlyByteBuf buf, ProfessionPacket packet) {
        buf.writeUtf(packet.professionId);
    }

    // Обработка пакета
    public static void handle(ProfessionPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() != null) {
                ProfessionSaveData data = ProfessionDataManager.get(context.player().level());
                data.setPlayerProfession(context.player().getUUID(), packet.professionId());
            }
        });
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
