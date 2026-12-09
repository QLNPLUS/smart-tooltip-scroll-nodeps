package com.stalemated.sts.neoforge;

import com.stalemated.sts.lib.helper.PlatformHelper;
import net.minecraft.client.option.KeyBinding;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.fml.loading.LoadingModList;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NeoForgePlatformHelper implements PlatformHelper {

    /** Key mappings registered before {@code RegisterKeyMappingsEvent} fires. */
    public static final List<KeyBinding> KEYBINDINGS = new ArrayList<>();

    @Override
    public Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public Path getGameDir() {
        return FMLPaths.GAMEDIR.get();
    }

    @Override
    public boolean isModLoaded(String modId) {
        ModList mods = ModList.get();
        return mods != null && mods.isLoaded(modId);
    }

    @Override
    public boolean isModLoadedAtLaunch(String modId) {
        LoadingModList mods = LoadingModList.get();
        return mods != null && mods.getModFileById(modId) != null;
    }

    @Override
    public void registerKeyBinding(KeyBinding keyBinding) {
        KEYBINDINGS.add(keyBinding);
    }

    @Override
    public boolean isDedicatedServer() {
        return FMLEnvironment.dist == Dist.DEDICATED_SERVER;
    }
}
