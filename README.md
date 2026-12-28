# Featherweight

Client-side Fabric mod for Minecraft 1.21 to 1.21.11 and 26.1 to 26.3.
**Status: source only. It has not been compiled or run in the game yet.**

## What it does
- Hides far-away dropped items, XP orbs, item frames and armor stands (named or glowing ones stay).
- Caps new particles per tick.
- Caps FPS when the window is not focused.

## Get the jars (no installs needed)
1. Create a new GitHub repository.
2. Upload the *contents* of this folder, including the hidden `.github` folder.
   If `.github` does not upload, use Add file > Create new file, name it
   `.github/workflows/build.yml`, and paste the file's contents.
3. Open the Actions tab, wait for the run, and download the artifact for your version.

Or build locally with JDK 25 and Gradle 9.6.0: `gradle build -Pminecraft_version=26.3`

## Install
Install Fabric Loader, then put the jar in your `mods` folder. Fabric API is not needed.

## For the big FPS gains
Also install Sodium (rendering), Lithium (game logic) and FerriteCore (memory),
each in the build matching your Minecraft version.

## Settings
`config/featherweight.properties`, created on first launch. 0 turns a feature off.
The log prints `[Featherweight] active: ...` when each feature's hook runs.

## If something is missing in game
Set the relevant distance to 0. Servers that build holograms or custom models from
items or armor stands may need this.
