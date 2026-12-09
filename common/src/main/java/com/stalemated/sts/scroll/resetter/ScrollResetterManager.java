package com.stalemated.sts.scroll.resetter;

public final class ScrollResetterManager {

    private ScrollResetterManager() {}

    /**
     * Registers resetters for other tooltip mods whose scroll state has to be cleared while an STS
     * tooltip is rendered. The 1.20.1 branch registers its Tooltip Overhaul compat here; that
     * compat has not been ported to this branch yet, so the list stays empty.
     */
    public static void register() {
    }
}
