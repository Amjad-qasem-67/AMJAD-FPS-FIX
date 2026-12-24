# AMJAD FPS FIX — Minecraft 1.16.5

A client-side Fabric mod project with a real settings screen accessible from the Minecraft title screen.

## Implemented
- Adds an AMJAD FPS FIX button to the title screen.
- Opens settings before entering a world or server.
- One-click performance preset: 4-chunk view distance, minimal particles, fast graphics, clouds off, mipmaps off and entity shadows off.
- Individual controls for view distance, particles, graphics, clouds, mipmap levels and entity shadows.
- Saves changes through Minecraft's options file.
- GitHub Actions builds the mod JAR.

## Important limitations
This first version changes actual Minecraft video settings. It does not yet downscale or rewrite third-party Resource Pack texture files, and it does not contain a custom chunk renderer or a guaranteed FPS-0 freeze fix. Mipmap level 0 disables mipmapping; it does not reduce source texture resolution. These features need separate implementation and testing.

## Build
Open Actions and run **Build AMJAD FPS FIX** (or push to main). Download the AMJAD-FPS-FIX artifact and place the resulting JAR in the Minecraft mods folder.

Target: Minecraft 1.16.5, Fabric Loader 0.20.1, Fabric API 0.42.0+1.16.
The project needs a GitHub Actions build test before it can be considered verified.
