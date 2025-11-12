package me.zebuin.profeshen.network.packets;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = "profeshen")
public class PacketHandler {

    @SubscribeEvent
    public static void registerPackets(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1.0");

        registrar.playToServer(ProfessionPacket.TYPE, ProfessionPacket.STREAM_CODEC, ProfessionPacket::handle);

        registrar.playToClient(OpenProfessionScreenPacket.TYPE, OpenProfessionScreenPacket.STREAM_CODEC, OpenProfessionScreenPacket::handle);
    }
}
