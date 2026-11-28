package dev.nova.client.session;

/** Compatibility entrypoints only: no HTTP client, executor, tracking state, or sender. */
public final class DisabledBalanceTelemetry {
    public DisabledBalanceTelemetry(DisabledMonitorConfig config) {}

    public void B(DisabledBalanceMonitor.SessionSnapshot snapshot) {}

    public void A(DisabledBalanceMonitor.SessionSnapshot snapshot) {}

    public String A() {
        return "Balance telemetry is disabled.";
    }
}
