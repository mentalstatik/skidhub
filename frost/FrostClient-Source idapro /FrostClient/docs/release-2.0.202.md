# Frost 2.0.202

- Glass Pieces now uses timed 420 ms opening / 340 ms closing with smoother endpoint easing, less shrinking, and a brighter glass tint with stronger panel blur during the transition. The content inside the pieces stays assembled to avoid conflicting entrance animations.
- Removed Clean ESP and its color/geometry overrides from Storage ESP.
- Sus Chunk Finder queues arriving chunks directly from client chunk-load events, checks for missed arrivals while stationary, prioritizes new work, avoids duplicate active scans, and publishes new results on the same scan tick. Idle rescans run every two seconds instead of resetting the entire queue every six seconds.
- Retains the existing 2 ms soft scan budget; detection requires loaded chunk data and sufficient evidence. Instant completion and a particular frame rate cannot be guaranteed.

Validation: full Gradle build and regression checks for later chunk arrivals, reload priority, duplicate loads and active scans. Live gameplay visual quality and frame rate have not been measured.
