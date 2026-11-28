# Frost 2.0.200

- Added Soft Slice, Cross Slice, Rising Slice and Sweep to Swing Animations. Each mirrors for both hands, respects Swing Strength and returns to its resting pose.
- Added Custom FOV under Visual, with a 30–170 degree slider (120 default). Retains vanilla movement/submersion effects and caps the resulting projection below 180 degrees.
- Nebula Sky's Follow Game FOV setting follows the custom base FOV.

Validation: full Gradle build includes swing endpoint checks for both arms and checks for the Custom FOV hook, dynamic effects, projection limits and disabled behavior. Live gameplay appearance still needs checking in Minecraft.
