package com.stalemated.sts.lib.util.state;

/**
 * A global flag that tooltip mods use to tell each other that a tooltip has its own size.
 * Inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork has no S-Lib
 * dependency. Nothing resets it on its own. Meant for the render thread.
 */
public final class SharedTooltipState {

    private SharedTooltipState() {}

    /**
     * If installed, STS will force a tooltip to abide by the custom dimensions rules when
     * another mod modifies this value.
     */
    public static boolean forceCustomDimensions = false;
}
