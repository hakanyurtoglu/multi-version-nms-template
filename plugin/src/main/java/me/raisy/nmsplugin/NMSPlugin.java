package me.raisy.nmsplugin;

import me.raisy.nmsplugin.api.NMSBridge;
import me.raisy.nmsplugin.nms.NMSBridgeImpl_1_21_11;
import org.bukkit.plugin.java.JavaPlugin;

public class NMSPlugin extends JavaPlugin {
    private NMSBridge nmsBridge;

    @Override
    public void onEnable() {
        getLogger().info(getServer().getMinecraftVersion());

        if (getServer().getMinecraftVersion().equals("1.21.11")) {
            getLogger().info("AAAAAAAAA");
            nmsBridge = new NMSBridgeImpl_1_21_11();
            getLogger().info("ffff+" + nmsBridge.getNMSServerVersion());
        }

    }
}