package com.zenya.utils.schematic;

import net.minecraft.client.gui.ParentElement;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.MouseInput;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

/** Uses the currently displayed vanilla screen for auction interactions. */
public final class BuilderInput {
    private final MinecraftClient mc = MinecraftClient.getInstance();

    public void slot(HandledScreen<?> expected, int slot) {
        if (mc.currentScreen != expected || mc.player == null || mc.interactionManager == null
                || !expected.getScreenHandler().getCursorStack().isEmpty()) {
            throw new IllegalStateException("Auction changed or cursor is occupied.");
        }
        mc.interactionManager.clickSlot(expected.getScreenHandler().syncId,slot,0,SlotActionType.PICKUP,mc.player);
    }

    public void button(Screen expected, String label) {
        if (mc.currentScreen != expected) throw new IllegalStateException("Dialog changed.");
        ButtonWidget button=find(expected,label);
        if(button==null) throw new IllegalStateException("Missing dialog button: "+label);
        button.onPress(new MouseInput(0,0));
    }

    private ButtonWidget find(ParentElement parent,String label) {
        ButtonWidget found=null;
        for(Element child:parent.children()) {
            ButtonWidget next=null;
            if(child instanceof ButtonWidget button && button.active && button.visible && button.getMessage().getString().equals(label)) next=button;
            else if(child instanceof ParentElement nested) next=find(nested,label);
            if(next!=null) {
                if(found!=null) throw new IllegalStateException("Ambiguous dialog button: "+label);
                found=next;
            }
        }
        return found;
    }
}
