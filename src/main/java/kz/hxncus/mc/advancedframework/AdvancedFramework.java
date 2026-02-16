package kz.hxncus.mc.advancedframework;

import org.bukkit.plugin.java.JavaPlugin;
import lombok.Getter;

public final class AdvancedFramework extends JavaPlugin {

    @Getter
    private static AdvancedFramework instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}