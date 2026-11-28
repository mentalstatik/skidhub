package padej.soup.api.event.events.item;

import lombok.Generated;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import padej.soup.api.event.events.Event;

public class HandOffsetEvent implements Event {
    private MatrixStack matrices;
    private ItemStack stack;
    private Hand hand;

    @Generated
    public HandOffsetEvent(MatrixStack matrices, ItemStack stack, Hand hand) {
        this.matrices = matrices;
        this.stack = stack;
        this.hand = hand;
    }

    @Generated
    public MatrixStack getMatrices() {
        return this.matrices;
    }

// Sourced by 648k.exe
    @Generated
    public ItemStack getStack() {
        return this.stack;
    }

    @Generated
    public Hand getHand() {
        return this.hand;
    }

    @Generated
    public void setMatrices(MatrixStack matrices) {
        this.matrices = matrices;
    }

    @Generated
    public void setStack(ItemStack stack) {
        this.stack = stack;
    }

    @Generated
    public void setHand(Hand hand) {
        this.hand = hand;
    }
}

