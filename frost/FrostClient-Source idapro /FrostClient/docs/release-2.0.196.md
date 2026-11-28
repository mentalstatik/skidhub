# Frost 2.0.196

- Restored separate animated module-list rows and width ordering. Row backgrounds use gradients without a blur pass per row.
- Removed Steady Mining View and its camera override. Normal block mining and gravel clearing select an unobstructed, reachable block without calling player rotation setters. A scoped target override supplies that block only during vanilla attack/break handling, restoring the usual crosshair afterward. Walking/corner turns and bridge placement still rotate. This changes targeting rather than hiding rotation; server acceptance of off-crosshair mining depends on server rules.
- Sus Chunk Finder now consumes multiple scan slices per tick under a two-millisecond soft budget, capped at 32 slices. Scan work checks the budget between slices; an individual slice or region rebuild can exceed it. Results rebuild every two ticks instead of ten. The spatial grouping and section filtering remain enabled.

Validation: build/regression checks include mining rotation-call exclusion, Minecraft input hook signatures, exact spatial grouping and existing route/render checks. No live server detection latency, FPS or mining acceptance benchmark was performed.
