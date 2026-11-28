# Frost 2.0.185

Public Configs uses a compact centered panel, capped at 527 × 357 GUI pixels. On smaller windows it scales down to fit within 82% of the available width and height. The layout keeps two cards per row with room for their controls.

Use counts have a separate text area from Like buttons. Titles reserve space for Close. Text is clipped to its own label bounds, including custom-font overhang. Navigation and status messages have separate rows inside the menu. Dialog actions and status messages also remain inside their panel, and dialog backgrounds are opaque to prevent underlying text from showing through. Opening a dialog clears old click targets immediately.

Checked layout bounds at GUI sizes from 320 × 240 through 1920 × 1080. Build checks passed; manual in-game visual verification is still needed.
