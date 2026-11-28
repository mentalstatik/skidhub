package dev.nova.client.session;

import net.minecraft.text.Text;

/** Removed A/D/A/y0: incoming payment messages must never trigger real payments. */
public final class DisabledPaymentAmplifier {
    private DisabledPaymentAmplifier() {}

    public static void acceptMessage(Text message) {
        // Intentionally disabled: the original multiplied received amounts by 1,000,000.
    }
}
