package com.stalemated.sts.scroll.resetter;

import com.stalemated.sts.compat.tooltipoverhaul.TooltipOverhaulCompat;
import com.stalemated.sts.resize.TooltipDimensionManager;
import com.stalemated.sts.scroll.TooltipScrollManager;

public final class ScrollResetterManager {

    private ScrollResetterManager() {}

    public static void register() {
        if (TooltipDimensionManager.IS_TO_LOADED) {
            TooltipScrollManager.registerResetter(new TooltipOverhaulCompat());
        }
    }
}
