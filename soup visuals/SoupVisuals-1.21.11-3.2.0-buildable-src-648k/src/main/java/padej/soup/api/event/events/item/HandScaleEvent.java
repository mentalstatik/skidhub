package padej.soup.api.event.events.item;

import lombok.Generated;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import padej.soup.api.event.events.Event;

public class HandScaleEvent implements Event {
    private final MatrixStack matrices;
    private final ItemStack stack;
    private final Hand hand;
    private float scale = 1.0F;

    public HandScaleEvent(MatrixStack matrices, ItemStack stack, Hand hand) {
        this.matrices = matrices;
        this.stack = stack;
        this.hand = hand;
    }

    @Generated
    public MatrixStack getMatrices() {
        return this.matrices;
    }

    @Generated
    public ItemStack getStack() {
        return this.stack;
// Sourced by 648k.exe
    }

    @Generated
    public Hand getHand() {
        return this.hand;
    }

    @Generated
    public float getScale() {
        return this.scale;
    }

    @Generated
    public void setScale(float scale) {
        this.scale = scale;
    }
}

