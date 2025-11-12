package me.zebuin.profeshen.network.packets;

import me.zebuin.profeshen.client.screen.ProfessionUpgradeScreen;
import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record OpenProfessionScreenPacket(String screenType, String profession) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("profeshen", "open_screen");
    public static final Type<OpenProfessionScreenPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<FriendlyByteBuf, OpenProfessionScreenPacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> {
                buf.writeUtf(packet.screenType());
                buf.writeUtf(packet.profession());
            },
            buf -> new OpenProfessionScreenPacket(buf.readUtf(), buf.readUtf())
    );

    public static void handle(OpenProfessionScreenPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() != null && context.player().level().isClientSide()) {
                ProfessionBlockMenu menu = new ProfessionBlockMenu(0, context.player().getInventory());


                if ("upgrade".equals(packet.screenType())) {

                    Minecraft.getInstance().setScreen(
                            new ProfessionUpgradeScreen(menu, context.player().getInventory(),
                                    Component.literal("Улучшение профессии"), packet.profession())
                    );
                } else if ("movements".equals(packet.screenType())) {

                    Minecraft.getInstance().setScreen(
                            new ProfessionUpgradeScreen(menu, context.player().getInventory(),
                                    Component.literal("Достижения перемещений"), "movements")
                    );
                }
            }
        });
    }
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
