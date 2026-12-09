package com.stalemated.sts.forge;

import com.stalemated.sts.lib.helper.PlatformHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.fml.loading.LoadingModList;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ForgePlatformHelper implements PlatformHelper {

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
        return Dist.DEDICATED_SERVER == FMLEnvironment.dist;
    }
}
