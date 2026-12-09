package com.stalemated.sts.config;

import com.stalemated.sts.resize.TitleOverflowMode;

/**
 * Config values. The comments that used to live on the fields are written into the
 * {@code _comments} block of {@code config/smart-tooltip-scroll.json} instead.
 */
public class STSConfig {
    public boolean custom_tooltip_dimensions = true;

    public TitleOverflowMode title_overflow_mode = TitleOverflowMode.SCROLL;

    public int max_height_percentage = 50;

    public int max_width_percentage = 50;

    public boolean lock_container_scrolling = true;

    public float scroll_smoothness = 0.25f;
}
