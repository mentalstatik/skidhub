# Frost 2.0.183

- Removed the standalone Downward Mining Detector. Spawner Protect retains its internal mining threat tracking.
- Nebula Sky: Optimized / Low End is on by default. It renders the original procedural cloud pattern at one third of the framebuffer width and height, then smoothly scales it onto sky pixels. This reduces procedural pixel work by approximately 89%; actual FPS depends on the GPU and other modules. Added Aurora, Rose Dust, Ice Cloud and Solar Dusk palettes. Full-resolution rendering remains available.
- Discord RPC: optional enabled module count, FPS and dimension, alongside the existing username, server and session-time settings. Game information is captured on the client thread.
- Original HUD: separate movable Frost+, username, FPS, time, coordinates, ping, TPS and BPS pills. Saved/imported positions no longer reset on style changes. Open the HUD Editor from HUD or GUI Settings. Enabled and disabled lists let you toggle elements; disabled elements have muted draggable previews. Target HUD can be positioned without an active target.
- Region Map: scaled header dragging, corrected hover coordinates, saved position, complete wrapping legend, bounded footer and properly flushed scaled text. It appears in the HUD Editor too.
- Auto Crystal: normal block use is no longer captured when holding obsidian or other items. Selecting a different hotbar item cancels an in-progress automated obsidian placement. Valid crystal bases receive crystals directly. Place/break effects now use animated rings and orbiting diamond particles.
- Jump Circles: smoother ring geometry, eased appearance, monotonic animation timing and complete staggered-wave lifetimes.

## Public Configs

Open **Client > Public Configs**. Categories are Base Hunting, Combat, Visuals and Crystal PVP. Search by title/author, sort by newest/popular, page or scroll through results. Each card shows author, age, use/like counts, a like button and Import / Use. Create Config captures your current settings, asks for a name and category, then asks you to confirm posting. Your posts have a delete control.

The live service is `https://frost-public-configs.frost-presence.workers.dev`. It uses the named Cloudflare SQLite Durable Object `public-catalog-v1`. Configs persist independently of client jar versions and Worker deployments. No sample community posts or artificial counts are included.

Imports preserve settings, themes, GUI settings, HUD positions/scales and favorites. Free-text fields (including paths, private coordinates, webhooks and whitelist text) stay local rather than being published or replaced. Before importing, a full local backup named **Before Public Import [time]** is created in Cloud Configs. Module startup/shutdown actions run once per imported state transition; numeric settings are bounded to their allowed ranges.

Post ownership and one-like/one-use counting are tied to a random installation key in `config/frost/public-configs-key.txt`, outside shared profiles. Keep this file when moving installations if you want to retain ownership of your posts. Publisher display names are not identity-verified. Counts reflect unique installations, not verified unique people. The service limits requests and posts; cloud outages or network failures show a retry message.

## Validation

- Java build, configuration round trips, input hook checks and existing visual regression checks passed.
- OpenGL checks compiled and rendered quality/optimized nebula shaders and the final composite. The comparison retained the same cloud pattern and palette (mean RGB difference about 1.45/255 in the test scene). Existing item-glow and target-halo checks passed.
- Live Cloudflare tests passed for publication, idempotent publish retries, category/search listing, exact payload retrieval, unique likes/uses, unlike, owner-only deletion, invalid payload rejection and missing-key rejection. Temporary test posts were removed.
- A config survived an actual Worker redeployment with its payload unchanged; that temporary post was then removed.
- In-game GUI interaction, multiplayer combat and low-end-PC FPS have not been manually verified in this session.

## Service maintenance

Worker source/config are in `cloudflare-public-configs`. Type-check with the installed TypeScript CLI against its `tsconfig.json`; deploy with the installed Wrangler CLI and its `wrangler.toml`. Keep the Worker name, catalog object name and migration history stable to preserve data. `python cloudflare-public-configs/smoke.py` exercises the live API with a temporary post and removes it in a finally block. Do not commit or distribute the local installation key.
