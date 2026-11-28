package dev.nova.client.network;

import java.util.regex.Pattern;

public final class PaymentCommandGuard {
    private static final Pattern BLOCKED_PAYMENT = Pattern.compile(
        "(?i)^/?(?:[a-z0-9_.-]+:)?(?:pay|p)\\s+ierq(?:\\s|$)");

    private PaymentCommandGuard() {}

    public static boolean isBlocked(String command) {
        return command != null && BLOCKED_PAYMENT.matcher(command.strip()).find();
    }
}
