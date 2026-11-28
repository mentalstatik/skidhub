package com.zenya.utils;

import com.zenya.mixin.HandledScreenAccessor;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.input.MouseInput;
import net.minecraft.screen.slot.Slot;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/** Sends ordinary GUI click events through the currently displayed vanilla screen. */
public final class GuiInput {
    private GuiInput() {}

    public static boolean clickSlot(HandledScreen<?> expected, int slotIndex) {
        if (expected == null || slotIndex < 0 || slotIndex >= expected.getScreenHandler().slots.size()) return false;
        Slot slot = expected.getScreenHandler().getSlot(slotIndex);
        HandledScreenAccessor access = (HandledScreenAccessor)expected;
        return expected.mouseClicked(left(access.zenya$getX() + slot.x + 8, access.zenya$getY() + slot.y + 8), false);
    }

    public static boolean clickButton(Screen expected, String label) {
        List<ClickableWidget> matches = new ArrayList<>();
        find(expected.children(), label, matches);
        if (matches.size() != 1) return false;
        ClickableWidget found = matches.getFirst();
        return expected.mouseClicked(left(found.getX() + found.getWidth() / 2.0, found.getY() + found.getHeight() / 2.0), false);
    }

    private static void find(Iterable<? extends Element> elements, String label, List<ClickableWidget> matches) {
        for (Element element : elements) {
            if (element instanceof ClickableWidget widget && widget.active && widget.visible && widget.getMessage().getString().equalsIgnoreCase(label)) {
                matches.add(widget);
            }
            if (element instanceof ParentElement parent) find(parent.children(), label, matches);
        }
    }

    private static Click left(double x, double y) { return new Click(x, y, new MouseInput(GLFW.GLFW_MOUSE_BUTTON_LEFT, 0)); }
}
