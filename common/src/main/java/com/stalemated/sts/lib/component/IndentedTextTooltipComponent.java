package com.stalemated.sts.lib.component;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.tooltip.OrderedTextTooltipComponent;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.text.OrderedText;
import org.joml.Matrix4f;

/**
 * A text tooltip line drawn {@code xOffset} pixels to the right.
 * Inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork has no S-Lib
 * dependency.
 */
public class IndentedTextTooltipComponent extends OrderedTextTooltipComponent {

    private final int xOffset;

    public IndentedTextTooltipComponent(OrderedText text, int xOffset) {
        super(text);
        this.xOffset = xOffset;
    }

    @Override
    public int getWidth(TextRenderer textRenderer) {
        return super.getWidth(textRenderer) + this.xOffset;
    }

    @Override
    public void drawText(TextRenderer textRenderer, int x, int y, Matrix4f matrix, VertexConsumerProvider.Immediate vertexConsumers) {
        super.drawText(textRenderer, x + this.xOffset, y, matrix, vertexConsumers);
    }
}
