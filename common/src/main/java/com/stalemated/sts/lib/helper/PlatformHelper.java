package com.stalemated.sts.lib.helper;

import net.minecraft.client.option.KeyBinding;

import java.nio.file.Path;
import java.util.ServiceLoader;

/**
 * Loader abstraction inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork
 * no longer needs S-Lib installed. Each platform module ships an implementation and registers it
 * through {@code META-INF/services/com.stalemated.sts.lib.helper.PlatformHelper}.
 */
public interface PlatformHelper {

    PlatformHelper INSTANCE = ServiceLoader.load(PlatformHelper.class)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("PlatformHelper implementation not found!"));

    Path getConfigDir();

    Path getGameDir();

    boolean isModLoaded(String modId);

    boolean isModLoadedAtLaunch(String modId);

    void registerKeyBinding(KeyBinding keyBinding);

    boolean isDedicatedServer();
}
