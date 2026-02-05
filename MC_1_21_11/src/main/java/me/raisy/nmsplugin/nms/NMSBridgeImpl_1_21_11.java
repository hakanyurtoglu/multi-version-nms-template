package me.raisy.nmsplugin.nms;


import me.raisy.nmsplugin.api.NMSBridge;
import net.minecraft.server.MinecraftServer;

public class NMSBridgeImpl_1_21_11 implements NMSBridge {
    @Override
    public String getNMSServerVersion() {
        return MinecraftServer.getServer().getServerVersion();
    }
}
