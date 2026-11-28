package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public final class NumberTextFormatter {

    private static final String[] parseSuffixes;

    private static final String[] displaySuffixes;

    private static final int[] suffixPowers;

    private static final Pattern numberPattern;

    private NumberTextFormatter() {
    }

    public static double parseNumber(String text) {
        if (text == null) {
            return Double.NaN;
        }
        String query = text.trim().toLowerCase(Locale.ROOT).replaceAll("[,\\s_]", "");
        while (!query.isEmpty() && (query.charAt(0) == '$' || query.charAt(0) == 8364 || query.charAt(0) == 163)) {
            query = query.substring(1);
        }
        if (query.isEmpty()) {
            return Double.NaN;
        }
        for (int suffixIndex = 0; suffixIndex < parseSuffixes.length; suffixIndex++) {
            if (query.endsWith(parseSuffixes[suffixIndex]) && query.length() > parseSuffixes[suffixIndex].length()) {
                String numberPart = query.substring(0, query.length() - parseSuffixes[suffixIndex].length());
                try {
                    return Double.parseDouble(numberPart) * Math.pow(10.0, suffixPowers[suffixIndex]);
                } catch (NumberFormatException numberFormatException) {
                    return Double.NaN;
                }
            }
        }
        try {
            return Double.parseDouble(query);
        } catch (NumberFormatException malformedNumber) {
            return Double.NaN;
        }
    }

    public static String formatShort(double input) {
        double magnitude = Math.abs(input);
        for (int suffixIndex = 0; suffixIndex < suffixPowers.length; suffixIndex++) {
            double threshold = Math.pow(10.0, suffixPowers[suffixIndex]);
            if (magnitude >= threshold) {
                double scaled = Math.round(input / threshold * 10.0) / 10.0;
                return formatDecimal(scaled) + displaySuffixes[suffixIndex];
            }
        }
        return Long.toString(Math.round(input));
    }

    public static String formatGrouped(double value) {
        return String.format(Locale.US, "%,d", (long) Math.floor(value));
    }

    public static String formatPlain(double value) {
        return Long.toString((long) Math.floor(value));
    }

    public static String format(double value, String mode) {
        return switch(mode) {
            case "Short" ->
                formatShort(value);
            case "Plain" ->
                formatPlain(value);
            default ->
                formatGrouped(value);
        };
    }

    private static String formatDecimal(double value) {
        return value == Math.floor(value) && !Double.isInfinite(value) ? Long.toString((long) value) : String.valueOf(value);
    }

    public static int[] lastNumberSpan(String text) {
        Matcher matcher = numberPattern.matcher(text);
        int start = -1;
        int end;
        for (end = -1; matcher.find(); end = matcher.end()) {
            start = matcher.start();
        }
        return start < 0 ? null : new int[] { start, end };
    }

    public static int[] firstNumberTailSpan(String text) {
        for (int digitIndex = 0; digitIndex < text.length(); digitIndex++) {
            if (Character.isDigit(text.charAt(digitIndex))) {
                return new int[] { digitIndex, text.length() };
            }
        }
        return null;
    }

    public static Text replaceLastNumber(Text source, String replacement) {
        return replaceNumber(source, replacement, false);
    }

    public static Text replaceFromFirstNumber(Text source, String replacement) {
        return replaceNumber(source, replacement, true);
    }

    private static Text replaceNumber(Text source, String replacement, boolean fromFirstNumber) {
        ArrayList<Style> styles = new ArrayList<>();
        ArrayList<String> segments = new ArrayList<>();
        source.visit((style, content) -> {
            styles.add(style);
            segments.add(content);
            return Optional.empty();
        }, Style.EMPTY);
        StringBuilder flatText = new StringBuilder();
        for (String segment : segments) {
            flatText.append(segment);
        }
        int[] span = fromFirstNumber ? firstNumberTailSpan(flatText.toString()) : lastNumberSpan(flatText.toString());
        if (span == null) {
            return source;
        }
        int spanStart = span[0];
        int spanEnd = span[1];
        MutableText mutableText = Text.empty();
        int cursor = 0;
        boolean replaced = false;
        for (int segmentIndex = 0; segmentIndex < segments.size(); segmentIndex++) {
            String segment = segments.get(segmentIndex);
            Style style = (Style) styles.get(segmentIndex);
            int segmentStart = cursor;
            int segmentEnd = cursor + segment.length();
            int prefixEnd = Math.min(segmentEnd, spanStart);
            if (prefixEnd > segmentStart) {
                mutableText.append(Text.literal(segment.substring(0, prefixEnd - segmentStart)).setStyle(style));
            }
            if (!replaced && spanStart >= segmentStart && spanStart < segmentEnd) {
                mutableText.append(Text.literal(replacement).setStyle(style));
                replaced = true;
            }
            int suffixStart = Math.max(segmentStart, spanEnd);
            if (segmentEnd > suffixStart) {
                mutableText.append(Text.literal(segment.substring(suffixStart - segmentStart)).setStyle(style));
            }
            cursor = segmentEnd;
        }
        if (!replaced) {
            mutableText.append(Text.literal(replacement));
        }
        return mutableText;
    }

    static {
        String[] suffixes = new String[] { "qt", "q", "t", "b", "m", "k" };
        parseSuffixes = suffixes;
        suffixes = new String[] { "QT", "Q", "T", "B", "M", "k" };
        displaySuffixes = suffixes;
        int[] powers = new int[] { 18, 15, 12, 9, 6, 3 };
        suffixPowers = powers;
        numberPattern = Pattern.compile("\\d[\\d.,]*(?:\\s?(?:[qQ][tT]|[kKmMbBtTqQ]))?");
    }
}
