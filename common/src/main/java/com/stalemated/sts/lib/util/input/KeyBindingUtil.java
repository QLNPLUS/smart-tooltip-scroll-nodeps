package com.stalemated.sts.lib.util.input;

import com.stalemated.sts.mixin.client.accessor.KeyBindingAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/**
 * Input helpers for reading key mappings while a screen is open.
 * Inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork has no S-Lib
 * dependency.
 */
public final class KeyBindingUtil {

    private KeyBindingUtil() {}

    /**
     * Returns whether the key or mouse button bound to {@code keyBinding} is held down right now.
     * Works while a screen is open, where {@link KeyBinding#isPressed()} is not updated.
     */
    public static boolean isKeyDownInGui(KeyBinding keyBinding) {
        if (keyBinding == null || keyBinding.isUnbound()) return false;

        long window = MinecraftClient.getInstance().getWindow().getHandle();
        InputUtil.Key boundKey = ((KeyBindingAccessor) keyBinding).getBoundKey();

        if (boundKey.getCategory() == InputUtil.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(window, boundKey.getCode()) == GLFW.GLFW_PRESS;
        }
        return InputUtil.isKeyPressed(window, boundKey.getCode());
    }
}
