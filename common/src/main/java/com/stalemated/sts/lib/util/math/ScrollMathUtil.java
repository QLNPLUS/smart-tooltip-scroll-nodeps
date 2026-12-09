package com.stalemated.sts.lib.util.math;

/**
 * Computes the scroll offset of text that is wider than its space.
 * Inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork has no S-Lib
 * dependency.
 */
public final class ScrollMathUtil {

    private static long globalStartTime = -1;
    private static long globalLastRenderTime = -1;
    private static int globalLastIdentity = -1;

    private ScrollMathUtil() {}

    /**
     * Calculates the horizontal pixel offset for a ping-pong scroll cycle with pauses at both
     * ends.
     *
     * @param overflowWidth number of pixels the text is wider than the visible area
     * @param speedPixelsPerSecond scroll speed in pixels per second
     * @param pauseMs pause duration in milliseconds at the start and end of each sweep
     * @param elapsedTime elapsed milliseconds since the scroll cycle began
     * @return horizontal offset in pixels, from 0 to {@code overflowWidth}
     */
    public static int calculateScrollOffset(int overflowWidth, double speedPixelsPerSecond, long pauseMs, long elapsedTime) {
        if (overflowWidth <= 0) return 0;
        if (speedPixelsPerSecond <= 0) return 0;
        if (pauseMs < 0) pauseMs = 0;

        double speed = speedPixelsPerSecond / 1000.0;
        long longPauseMs = pauseMs;
        long travelTime = Math.max(1, (long) (overflowWidth / speed));
        long halfCycle = travelTime + longPauseMs;
        long totalCycle = 2 * halfCycle;
        long cycleTime = Math.floorMod(elapsedTime, totalCycle);

        double progress;
        if (cycleTime < longPauseMs) {
            progress = 0.0; // Start pause
        } else if (cycleTime < halfCycle) {
            progress = (double) (cycleTime - longPauseMs) / travelTime; // Moving right
        } else if (cycleTime < halfCycle + longPauseMs) {
            progress = 1.0; // End pause
        } else {
            progress = 1.0 - ((double) (cycleTime - (halfCycle + longPauseMs)) / travelTime); // Moving left
        }

        return (int) (progress * overflowWidth);
    }

    /**
     * Determines the elapsed time for a tooltip that is recreated every frame.
     * Resets the timer if more than 100ms have passed since the last render, or if the identity
     * changes.
     *
     * @param identity identity of the tooltip currently being rendered
     * @return elapsed milliseconds since the current cycle began
     */
    public static long getTooltipElapsedTime(int identity) {
        long currentTime = System.currentTimeMillis();
        if (globalStartTime == -1 || (currentTime - globalLastRenderTime) > 100 || identity != globalLastIdentity) {
            globalStartTime = currentTime;
            globalLastIdentity = identity;
        }
        globalLastRenderTime = currentTime;
        return currentTime - globalStartTime;
    }
}
