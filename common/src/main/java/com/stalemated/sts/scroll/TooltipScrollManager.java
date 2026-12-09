package com.stalemated.sts.scroll;

import com.stalemated.sts.scroll.identity.TooltipIdentityContext;
import com.stalemated.sts.scroll.identity.TooltipIdentityTracker;
import com.stalemated.sts.scroll.resetter.ExternalScrollStateResetter;

import java.util.ArrayList;
import java.util.List;

/**
 * Owns the tooltip scroll state. Ported from the 1.20.1 branch so that scrolling is reset when the
 * hovered tooltip changes instead of only when the mouse leaves it for a while.
 */
public class TooltipScrollManager {
    public static final TooltipScrollManager INSTANCE = new TooltipScrollManager();

    private final ScrollState scrollState = new ScrollState();
    private final TooltipIdentityTracker identityTracker = new TooltipIdentityTracker();
    private final List<ExternalScrollStateResetter> externalResetters = new ArrayList<>();

    private TooltipScrollManager() {}

    public static void registerResetter(ExternalScrollStateResetter resetter) {
        INSTANCE.externalResetters.add(resetter);
    }

    /** Called once per rendered tooltip: resets on tooltip change, then updates the scroll range. */
    public static void onTooltipRendered(int newMaxScroll, TooltipIdentityContext context) {
        INSTANCE.handleRendered(newMaxScroll, context);
    }

    /** Keeps the previous branch behaviour for callers that only know the new scroll range. */
    public static void updateMaxScroll(int newMaxScroll) {
        INSTANCE.scrollState.updateMaxScroll(newMaxScroll, System.currentTimeMillis());
    }

    public static boolean scroll(double amount) {
        return INSTANCE.scrollState.scroll(amount, System.currentTimeMillis());
    }

    public static int getScrollOffset() {
        return INSTANCE.scrollState.getScrollOffset(System.currentTimeMillis());
    }

    private void handleRendered(int newMaxScroll, TooltipIdentityContext context) {
        long currentTime = System.currentTimeMillis();

        boolean isDifferentTooltip = context != null && this.identityTracker.hasTooltipChanged(context);

        if (isDifferentTooltip || this.scrollState.isUnhovered(currentTime)) {
            this.scrollState.reset(currentTime);
        }

        if (context != null) {
            this.identityTracker.updateIdentity(context);
        }

        this.scrollState.markRendered(currentTime);

        for (ExternalScrollStateResetter resetter : this.externalResetters) {
            resetter.resetState();
        }

        this.scrollState.updateMaxScroll(newMaxScroll, currentTime);
    }
}
