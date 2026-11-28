package dev.nova.client.util;

/** Preserves the original throwable type across reconstructed exception paths. */
public final class ReconstructedExceptions {
    private ReconstructedExceptions() {}

    public static <T extends Throwable> RuntimeException rethrow(Throwable cause) throws T {
        throw (T) cause;
    }
}
