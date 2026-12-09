package com.stalemated.sts.config;

import com.stalemated.sts.resize.TitleOverflowMode;
import com.stalemated.sts.scroll.easing.ScrollEasingStyle;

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

    public ScrollEasingStyle scroll_easing_style = ScrollEasingStyle.SMOOTH;

    public float scroll_smoothness = 0.25f;

    public float lines_per_scroll = 1.5f;

    public boolean title_centering = true;

    public double title_scroll_speed = 25;

    public int title_scroll_pause_time_ms = 2000;

    public boolean obscure_compat = true;

    public boolean tooltip_overhaul_compat = true;
}
