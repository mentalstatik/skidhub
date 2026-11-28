package com.zenya.utils.schematic;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record AuctionPrice(BigDecimal displayed, BigDecimal upperBound) {
    private static final Pattern FORMAT = Pattern.compile("^\\$\\s*([0-9]+(?:\\.[0-9]+)?)([KMBT]?)$", 2);

    public static AuctionPrice parse(String text) {
        Matcher match = FORMAT.matcher(text.trim());
        if (!match.matches()) {
            throw new IllegalArgumentException("Unknown auction price: " + text);
        }
        BigDecimal number = new BigDecimal(match.group(1));
        int power = switch (match.group(2).toUpperCase(Locale.ROOT)) {
            case "K" -> 3;
            case "M" -> 6;
            case "B" -> 9;
            case "T" -> 12;
            default -> 0;
        };
        BigDecimal value = number.scaleByPowerOfTen(power);
        if (value.signum() <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }
        BigDecimal rounding = power == 0 ? BigDecimal.ZERO : BigDecimal.ONE.scaleByPowerOfTen(power - number.scale());
        return new AuctionPrice(value, value.add(rounding));
    }
}

