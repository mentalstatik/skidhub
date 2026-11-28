package com.zenya.presence;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** Atomic snapshots prevent temporary empty badges during an asynchronous refresh. */
public final class FrostUserManager {
    private static volatile Set<UUID> frostUsers = Set.of();
    private FrostUserManager() {}
    public static boolean isFrostUser(UUID uuid) { return uuid != null && frostUsers.contains(uuid); }
    public static synchronized void addUser(UUID uuid) {
        if (uuid == null || frostUsers.contains(uuid)) return;
        Set<UUID> next = new HashSet<>(frostUsers);
        next.add(uuid);
        frostUsers = Set.copyOf(next);
    }
    public static synchronized void removeUser(UUID uuid) {
        Set<UUID> next = new HashSet<>(frostUsers);
        next.remove(uuid);
        frostUsers = Set.copyOf(next);
    }
    public static synchronized void updateUsers(Collection<UUID> users) {
        frostUsers = users == null ? Set.of() : Set.copyOf(users);
    }
    public static synchronized void clear() { frostUsers = Set.of(); }
    public static Set<UUID> snapshot() { return frostUsers; }
}
