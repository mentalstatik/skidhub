package com.zenya.module.modules.donut;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.function.IntFunction;

/** Compares a fresh server container snapshot with the pre-transfer inventory. */
public final class SpawnerStorageCheck {
    private SpawnerStorageCheck() {}
    public static boolean validLayout(int chestSlots, int totalSlots) {
        return chestSlots >= 9 && chestSlots <= 54 && chestSlots % 9 == 0 && totalSlots == chestSlots + 36;
    }
    public static <T> boolean applied(List<T> server, int localSize, IntFunction<T> local,
            int serverRevision, int localRevision, ToIntFunction<T> amount, BiPredicate<T, T> same) {
        if (localSize != server.size() || localRevision < serverRevision) return false;
        for (int i = 0; i < localSize; i++) {
            T actual = local.apply(i), expected = server.get(i);
            if (amount.applyAsInt(actual) != amount.applyAsInt(expected) || !same.test(actual, expected)) return false;
        }
        return true;
    }
    public static <T> boolean confirmed(List<T> before, List<T> expected, List<T> server, boolean all,
            ToIntFunction<T> amount, BiPredicate<T, T> same, Predicate<T> priority) {
        int chestSlots = before.size();
        if (!validLayout(chestSlots, server.size())) return false;
        for (T sample : expected) {
            if (count(server.subList(0, chestSlots), sample, amount, same) - count(before, sample, amount, same)
                    < count(expected, sample, amount, same)) return false;
        }
        for (T carried : server.subList(chestSlots, server.size()))
            if (amount.applyAsInt(carried) > 0 && (all || priority.test(carried))) return false;
        return true;
    }
    private static <T> int count(List<T> stacks, T sample, ToIntFunction<T> amount, BiPredicate<T, T> same) {
        int total = 0;
        for (T stack : stacks) if (same.test(stack, sample)) total += amount.applyAsInt(stack);
        return total;
    }
}
