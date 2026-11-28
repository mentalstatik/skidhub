# Auto Schematic Builder

## Setup

Install Litematica 0.26.16 and MaLiLib 0.27.20 for Minecraft 1.21.11 alongside Frost. They are optional for the rest of Frost; `.litematic` loading requires them. The build compiles directly against their typed APIs. Gradle 9.5.0 and Loom 1.17.20 match these releases.

Put `.litematic`, `.schem` (Sponge v2/v3), or `.nbt` structures in the running Minecraft instance's `schematics` folder. Nested folders up to four levels and uppercase extensions are supported.

## Preview and load

Open MISC > Auto Schematic Builder > **Base Preview**. The file list refreshes every second; click any file to load it immediately. The first available file is selected when enabling an empty builder. Next File also loads its selection. Origin defaults to your current block position, or set `Origin` to `x,y,z` before loading.

The preview includes a textured isometric overview made from Minecraft item models, quarter-turn rotation, zoom, block-state hover labels, and Y-layer cutaway controls to reveal the interior. It shows every included non-air cell, rather than sampling the base. Item-model orientation is illustrative; the native Litematica world hologram renders the actual schematic states and orientation. Very large previews may be expensive to render.

The materials panel pages through each block item with total, remaining and inventory shortage counts. Costs are the per-item auction quote for the shortages recorded during **Estimate Auction House**, including full listings/stacks and conservative abbreviated-price rounding. Prices are not invented or live market promises. Re-estimate after changing inventory or the world. Opening Base Preview does not purchase anything.

## Start Building (automatic)

Use **Start Building** in the module or preview, then close the menu. It loads the selected schematic at Origin (your current block position when blank), creates its hologram, scans auction prices, buys all missing materials, verifies delivery, and starts building. There is no pause after the estimate and no required manual price setup. In this automatic mode, the old Max Spend and Budget Margin settings do not set a spending cap; the per-listing confirmation rule below applies instead.

Matching offers are read from verified Lowest Price auction pages and sorted by conservative total listing price. Each purchase refreshes the current item search. If a selected listing disappears before purchase confirmation, or the server explicitly reports that it was sold/expired, the builder refreshes and skips that unavailable offer to select the next cheapest available listing. Up to eight consecutive unavailable offers are retried. Unknown outcomes after a purchase confirmation do not retry automatically because payment may already have happened.

A listing whose total price is **$1,000,000 or more** requires approval. Abbreviated prices use their conservative upper bound, so a rounded display that could reach $1M also asks. Chat opens with the item, quantity, displayed price and reserved upper bound, followed by clickable **YES / NO**. Typing yes/no also works. Approval is bound to that exact confirmation and is single-use; a replacement expensive listing asks again. Reading the prompt does not time out. No cancels the operation. Confirmation buttons and typed replies stay local to Frost.

All items must fit in inventory before construction starts. Existing health, loaded-area, support-path, inventory, item identity and confirmation checks remain in force. This action does not bypass unsupported schematic blocks or uncertain purchase outcomes.

## Estimate, approve, buy and build (manual option)

Use **Estimate Auction House** in the module or Base Preview. The action enables the module if needed. Close the menu to start scanning exact matching auction listings for every missing material. Scanning does not purchase anything.

After the estimate, chat shows the quote and the maximum spending limit, then asks whether to continue. Type exactly **yes** or **no** (case-insensitive). While that prompt is pending, the reply is handled locally and is not sent to the server. Other chat messages are unaffected. Yes is single-use; stop, disable, reload, a new estimate or world change invalidates the pending prompt.

**Yes** buys all missing items first. Delivery is verified before building starts automatically. Each purchase round is fitted to the free inventory right now, so the inventory is not pegged full the whole run — anything that merges into existing stacks is bought even when the inventory is completely full, and the rest is re-bought automatically on later restock rounds. If nothing fits at all, it frees space on its own: it withdraws needed items from a carried shulker, stashes unneeded blocks in one, sells or drops blocks this build no longer uses, and buys another shulker when nothing else frees space.

Stacks are bought as stacks: when a stack or more of something is needed, the search runs `/ah stack <item>` first and falls back to the plain name if the auction has no such search, and offers are chosen by total bill to cover the need rather than by listing price alone. If the server confirms a purchase but the items never reach the inventory, that stock is recorded as paid for and never bought a second time — once it lands, the debt clears itself. An order where nothing at all arrived (and the server never confirmed the sale) is refunded and re-ordered up to four times before the item is skipped and re-checked on a later restock round. Items the auction cannot supply are reported and skipped; the build continues without them. The run never stops for money, stock, focus, death or inventory space — it retries, refits and continues from the world's state. If materials disappear during construction, affected tasks wait for that item while other ready tasks continue, and a restock purchase fires automatically. Items the auction cannot supply are reported and skipped; the build continues without them and the market is re-checked on later restock rounds. The run never stops for money, stock, focus, death or inventory space — it retries, refits and continues from the world's state.

**No** cancels without buying. **Stop** cancels an active operation. Opening a menu pauses placement. Completion is verified against every schematic block and announced in chat, the action bar, a custom completion toast and a sound.

The HUD uses rounded surfaces and a smoothly animated progress bar, with custom Frost typography. During estimation and buying it shows the number of material units scanned/delivered. During construction it shows verified blocks and an approximate remaining time/local finish time. Pauses and stop/completion states have distinct labels. The Base Preview has separate schematic/material tabs, rounded controls, custom font, adaptive scaling for small windows, and the Start Building action.

**Build Overlay** enables Litematica's native world hologram for `.litematic` files, the base boundary, cyan outlines, red conflict outlines, and green current-target highlighting. Cyan outlines are limited to 2,048 nearby cells; the native hologram covers the whole base. Litematica's own render settings must permit schematic rendering. Disabling the module or changing worlds removes only Frost's temporary placement. The HUD displays verified progress, estimated time remaining and approximate local finish time after at least three new verified blocks.

## Scheduling and verification (2.0.238)

The active scheduler uses explicit per-task states and the lowest unfinished layer. It chooses any valid reachable task in that layer, preferring the held item, then support priority and distance. Blocked or out-of-reach tasks do not force slot changes. The existing safe walking and smooth rotation systems remain available when a suitable placement position can be reached.

Support prerequisites are separate from watched neighbors. Wall signs use their actual attachment, ceiling signs use the support above, and rails/redstone/floor attachments use the required support below. The scheduler can follow declared dependencies into an adjacent layer and return to the unfinished layer. An unrelated upper neighbor is not a dependency. Cycles wait for external support rather than creating an endless retry loop.

The scheduler runs on client ticks even when the module is waiting. Relevant server block updates wake dependency checks; changed inventory, player position and watched block/path states are polled without sending repeated placement requests. Failed tasks retain state, reason, attempt count and observed conditions. There is no pass limit or global retry count in the active placement path. Legacy pass helpers remain for compatibility, not completion decisions.

Each placement has a separate pending verification record. Matching BlockUpdate or ChunkDeltaUpdate observations can confirm after three client ticks. If updates are absent or incomplete, exact stable world state can be used after 80 ticks, provided received updates do not contradict it. Linked parts must agree before completion. Partial slab/candle quantities continue toward the final quantity; a partial acknowledgement cannot confirm a client-only complete block. Rejected ghost states are excluded from scheduler completion. Unloaded targets defer individually and are checked on reload.

Native placement predictions preserve facing, axis, half, hinge and attachment. The face search samples a grid rather than a single diagonal. Interactive supports use crouching so placement does not simply activate them. Repeater delay, comparator mode, and hand-operable door/trapdoor/gate open states are finished with ordinary use interactions and verified afterward. This does not automatically wire redstone for iron doors or reproduce arbitrary dynamic states.

MaterialRequirementService is shared by preview, estimation, purchasing, startup and resume. Doors/beds have one primary item task; double slabs, candles and other quantities count actual units. Correct blocks and compatible partial quantities are subtracted. Supported state-only adjustments require no replacement item. Signs and containers remain physical automatic tasks, with text/contents/configuration listed separately as optional setup.

The startup inventory check waits for fresh stable counts and reports registry item, required, available and missing quantities on failure. Resume keeps the loaded schematic and origin, rescans the world, recalculates remaining materials and rebuilds queues without buying anything. Obstructions are reported per task; they no longer prevent all ready positions from starting after verification.

The HUD reports the current layer, verified progress, state counts, held item and target. Debug Classification enables deduplicated task transitions and verification details in logs/latest.log. Completion requires every automatic task and its linked positions to match; optional/manual tasks remain clearly listed.

## Limits and validation

Limits: 16 MiB compressed, 64 MiB decoded NBT, 32,768 bounding-volume cells, and 128 blocks per side. Litematica negative subregions and offsets are supported; conflicting overlapping regions are rejected. Schematic entities, container contents, sign text, crafter configuration and fluid/waterlogging setup remain manual. Unsupported or inaccessible placement can require player intervention; there is no flight, teleporting, scaffolding generation, terrain mining, or direct server-world editing.

The full Gradle build covers scheduler progression from a simulated 5/34 to 34/34, layer ordering, item grouping, dependency cycles, targeted wake rules, delayed/rejected/partial acknowledgements, and existing auction/inventory/visual regressions. Real 1.21.11 block-state tests cover native material identities, linked door ownership, double slabs, candles, optional sign text, supports and state adjustments. The test-only mapped-game loader repairs package/protected access for headless named Minecraft classes; it is not shipped in the client.

Live multiplayer placement, the user's exact schematic, auction transactions and visual behavior have not been tested in a running Minecraft session. Automated scenarios verify the scheduling policies, not a guarantee that every survival schematic is physically buildable.
