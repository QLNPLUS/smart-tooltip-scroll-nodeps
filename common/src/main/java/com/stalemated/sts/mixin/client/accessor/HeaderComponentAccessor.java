package com.stalemated.sts.mixin.client.accessor;

import dev.obscuria.fragmentum.api.common.color.ARGB;
import dev.obscuria.tooltips.client.component.HeaderComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Obscure Tooltips 4.x keeps the header delimiter colours in private static fields instead of on
 * the record, so the replacement header used by STS has to read them through an accessor.
 */
@Pseudo
@Mixin(HeaderComponent.class)
public interface HeaderComponentAccessor {

    @Accessor("SEPARATOR_EDGE")
    static ARGB sts$separatorEdge() {
        throw new AssertionError("mixin");
    }

    @Accessor("SEPARATOR_CENTER")
    static ARGB sts$separatorCenter() {
        throw new AssertionError("mixin");
    }
}
