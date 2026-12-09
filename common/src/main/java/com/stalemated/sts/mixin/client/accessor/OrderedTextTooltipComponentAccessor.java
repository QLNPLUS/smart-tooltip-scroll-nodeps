package com.stalemated.sts.mixin.client.accessor;

import net.minecraft.client.gui.tooltip.OrderedTextTooltipComponent;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the text of a vanilla text tooltip line so that STS can wrap and re-indent it.
 * Replaces the equivalent S-Lib accessor that this fork no longer depends on.
 */
@Mixin(OrderedTextTooltipComponent.class)
public interface OrderedTextTooltipComponentAccessor {
    @Accessor("text")
    OrderedText getText();
}
