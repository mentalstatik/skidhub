# Frost 2.0.197

Removed the off-crosshair mining mixin and its registration. Auto Miner now visibly aims at each mining target, verifies the actual view ray and Minecraft's crosshair agree, and holds attack through PvpInputManager. Gravel clearing follows the same rule. While turning or waiting for the crosshair to update, the miner releases its attack input through the existing tick cleanup. Yaw and pitch changes ramp their speed for mining as well as bridging.

The final movement pass adopts Tunnel Base Finder's damped turn-speed curve and continuous forward/sprint behavior while approaching layer blocks. Auto Miner keeps its existing alignment, selected-route and floor-support checks. Turns have no random camera drift and are capped to avoid overshooting; precise bridge clearance remains stationary and sneaking.

Movement, hotbar selection and placement retain the existing keyboard/mouse binding system. The module does not construct breaking packets or directly invoke block-breaking methods. Minecraft itself still sends normal gameplay packets in response to those inputs. Server acceptance of automation is not guaranteed.

Build validation covers view-ray/aim/input calls, absence of crosshair writes in mining, existing checks against direct interaction and packet calls, and the full regression suite. Live multiplayer behavior has not been tested.
