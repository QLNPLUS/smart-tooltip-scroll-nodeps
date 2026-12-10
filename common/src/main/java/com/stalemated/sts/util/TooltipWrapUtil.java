package com.stalemated.sts.util;

import com.stalemated.sts.lib.component.IndentedTextTooltipComponent;
import com.stalemated.sts.lib.util.style.TooltipStyleUtils;
import com.stalemated.sts.compat.legendarytooltips.LegendaryTooltipsCompat;
import com.stalemated.sts.resize.TooltipDimensionManager;
import com.stalemated.sts.resize.components.StsIndentedTextTooltipComponent;
import com.stalemated.sts.resize.components.WrappedTitleTooltipComponent;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.text.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.stalemated.sts.resize.TooltipDimensionManager.IS_LT_LOADED;

public class TooltipWrapUtil {
    public static boolean isHandlingCustomWrap = false;

    public static List<TooltipComponent> wrapComponents(List<TooltipComponent> components, int targetWidth, TextRenderer textRenderer, boolean isTitle) {
        List<TooltipComponent> wrappedComponents = new ArrayList<>();

        for (TooltipComponent comp : components) {
            boolean wrappedFallback = false;

            if (textRenderer != null) {
                Optional<OrderedText> extracted = TooltipStyleUtils.getExtractedTextValue(comp);

                if (extracted.isPresent()) {
                    OrderedText value = extracted.get();

                    if (textRenderer.getWidth(value) > targetWidth) {
                        MutableText mutable = TooltipStyleUtils.convertOrderedTextToMutable(value);
                        wrappedFallback = handleCustomWrap(targetWidth, textRenderer, wrappedComponents, mutable, isTitle);
                    }
                }
            }
            if (wrappedFallback) continue;
            wrappedComponents.add(comp);
        }
        return wrappedComponents;
    }

    public static boolean handleCustomWrap(int targetWidth, TextRenderer textRenderer, List<TooltipComponent> wrappedComponents, StringVisitable visitable, boolean isTitle) {
        isHandlingCustomWrap = true;
        List<OrderedText> wrapped = new ArrayList<>(textRenderer.wrapLines(visitable, targetWidth));
        isHandlingCustomWrap = false;

        List<TooltipComponent> titleLines = new ArrayList<>();
        int currentOffset = TooltipDimensionManager.bodyComponentList.isEmpty() ? TooltipDimensionManager.getModelOffset() : 0;

        for (int i = 0; i < wrapped.size(); i++) {
            OrderedText w = wrapped.get(i);

            if (isTitle) {
                if (i == 0) {
                    if (TooltipStyleUtils.convertOrderedTextToMutable(w).getString().isBlank()) {
                        continue;
                    }
                }
                titleLines.add(createTitleLine(w, currentOffset, getPadding(wrapped, i)));
            } else {
                wrappedComponents.add(TooltipComponent.of(w));
            }
        }

        if (isTitle && !titleLines.isEmpty()) {
            if (titleLines.size() == 1) {
                wrappedComponents.add(titleLines.getFirst());
            } else {
                if (IS_LT_LOADED) {
                    if (!TooltipDimensionManager.bodyComponentList.isEmpty()) {
                        wrappedComponents.addAll(titleLines);
                    } else {
                        wrappedComponents.add(new WrappedTitleTooltipComponent(titleLines));
                    }
                } else {
                    wrappedComponents.add(new WrappedTitleTooltipComponent(titleLines));
                }
            }
        }
        return true;
    }

    private static TooltipComponent createTitleLine(OrderedText text, int xOffset, int padding) {
        if (padding > 0) return new StsIndentedTextTooltipComponent(text, xOffset, padding);
        return new IndentedTextTooltipComponent(text, xOffset);
    }

    public static int getPadding(List<OrderedText> wrapped, int i) {
        int padding = 0;
        if (IS_LT_LOADED) {
            padding = LegendaryTooltipsCompat.getPadding(wrapped, i, padding);
        }
        return padding;
    }

    public static List<TooltipComponent> mergeComponents(List<TooltipComponent> components) {        if (components.size() <= 1) return components;

        MutableText merged = Text.empty();
        for (TooltipComponent comp : components) {
            Optional<OrderedText> extracted = TooltipStyleUtils.getExtractedTextValue(comp);

            if (extracted.isPresent()) {
                if (!merged.getString().isEmpty()) {
                    merged.append(Text.literal(" "));
                }
                merged.append(TooltipStyleUtils.convertOrderedTextToMutable(extracted.get()));
            }
        }

        if (merged.getString().isEmpty()) {
            return components;
        }

        List<TooltipComponent> mergedList = new ArrayList<>();
        mergedList.add(TooltipComponent.of(merged.asOrderedText()));
        return mergedList;
    }
}
