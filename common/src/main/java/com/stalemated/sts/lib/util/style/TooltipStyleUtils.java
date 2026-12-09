package com.stalemated.sts.lib.util.style;

import com.stalemated.sts.mixin.client.accessor.OrderedTextTooltipComponentAccessor;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.util.Optional;

/**
 * Turns {@link StringVisitable} and {@link OrderedText} into a {@link MutableText} that keeps the
 * styles, and reads the text of tooltip lines. Inlined from S-Lib (MIT, Copyright (c) 2026
 * Stalemated) so that this fork has no S-Lib dependency.
 */
public final class TooltipStyleUtils {

    private TooltipStyleUtils() {}

    private static final class StyleAccumulator {
        private final MutableText result = Text.empty();
        private final StringBuilder currentText = new StringBuilder();
        private Style currentStyle = Style.EMPTY;

        void append(Style style, String text) {
            flushIfStyleChanged(style);
            currentText.append(text);
        }

        void append(Style style, int codePoint) {
            flushIfStyleChanged(style);
            currentText.appendCodePoint(codePoint);
        }

        private void flushIfStyleChanged(Style newStyle) {
            if (!newStyle.equals(currentStyle) && !currentText.isEmpty()) {
                result.append(Text.literal(currentText.toString()).setStyle(currentStyle));
                currentText.setLength(0);
            }
            currentStyle = newStyle;
        }

        MutableText build() {
            if (!currentText.isEmpty()) {
                result.append(Text.literal(currentText.toString()).setStyle(currentStyle));
                currentText.setLength(0);
            }
            return result;
        }
    }

    public static MutableText preserveStyles(StringVisitable visitable) {
        StyleAccumulator acc = new StyleAccumulator();
        visitable.visit((style, string) -> {
            acc.append(style, string);
            return Optional.empty();
        }, Style.EMPTY);
        return acc.build();
    }

    public static MutableText convertOrderedTextToMutable(OrderedText orderedText) {
        StyleAccumulator acc = new StyleAccumulator();
        orderedText.accept((index, style, codePoint) -> {
            acc.append(style, codePoint);
            return true;
        });
        return acc.build();
    }

    public static Optional<OrderedText> getExtractedTextValue(TooltipComponent comp) {
        if (comp instanceof OrderedTextTooltipComponentAccessor accessor) {
            return Optional.ofNullable(accessor.getText());
        }
        return Optional.empty();
    }

    public static String getComponentString(TooltipComponent comp) {
        StringBuilder sb = new StringBuilder();
        Optional<OrderedText> extracted = getExtractedTextValue(comp);

        extracted.ifPresent(value -> value.accept((index, style, codePoint) -> {
            sb.appendCodePoint(codePoint);
            return true;
        }));
        return sb.toString();
    }
}
