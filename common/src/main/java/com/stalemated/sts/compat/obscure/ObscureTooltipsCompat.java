package com.stalemated.sts.compat.obscure;

import com.stalemated.sts.config.ConfigManager;
import net.minecraft.client.gui.tooltip.TooltipComponent;

import java.util.List;

/**
 * Obscure Tooltips compat for 1.21.1.
 * <p>
 * The 1.20.1 branch also re-lays-out Obscure tooltips. That needs Obscure 4.x' header internals and
 * the fragmentum colour type, and both current releases are built with a Loom version this
 * Architectury build cannot consume. So this branch only makes STS stay out of Obscure's way:
 * tooltips Obscure renders keep Obscure's own layout instead of being re-dimensioned by STS.
 * Detection is name based so the mod stays an optional dependency.
 */
public final class ObscureTooltipsCompat {

    private static final String STACK_BUFFER_CLASS = "dev.obscuria.tooltips.client.component.StackBuffer";

    private ObscureTooltipsCompat() {}

    public static boolean isCompatActive() {
        return ConfigManager.getConfig().custom_tooltip_dimensions && ConfigManager.getConfig().obscure_compat;
    }

    public static boolean isObscureHandling(List<TooltipComponent> components) {
        if (components == null || components.isEmpty()) return false;

        for (TooltipComponent comp : components) {
            if (comp == null) continue;

            String className = comp.getClass().getName();
            if (className.equals(STACK_BUFFER_CLASS) || className.contains("ClientGroupTooltip")) {
                return true;
            }
        }
        return false;
    }
}
