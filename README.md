# Cinematic Backpack Compat

A small Fabric compatibility addon for **Cinematic Interactions** and **Traveler's Backpack**.

Cinematic Interactions normally excludes Traveler's Backpack's custom shaped recipes from its cinematic crafting preview and recipe guide. This addon lets those recipes reach the existing cinematic system and displays them in the recipe guide. Crafting stays with Minecraft and Traveler's Backpack; the addon adds no items, recipes, commands, or configuration.

## Downloads and compatibility

Two separate JARs are supplied. Install **only the one matching your Minecraft version**.

| Minecraft | Fabric Loader | Cinematic Interactions | Traveler's Backpack | Status |
| --- | --- | --- | --- | --- |
| 26.2 | 0.20.1 | 0.18.30 | 11.3.4 | Singleplayer tested |
| 26.3 | 0.20.1 | 0.18.30 | 11.4.3 | Singleplayer tested |

Java 25 or newer is required. Dedicated-server multiplayer has **not** been tested. The addon is unofficial and is not affiliated with either original project.

Because the patch uses Cinematic Interactions internals, later versions of that mod may require a compatibility update. Dependencies intentionally match the versions that were tested; this prevents loading against unknown implementations by accident.

## Build from source

The two builds share one Java source tree. Configure `minecraft_version` and `travelersbackpack_version` in `gradle.properties`, or override them on the Gradle command line. Use Java 25 and a compatible Gradle installation.

Before building, place the original matching dependency JARs at:

- `libs/cinematic.jar`
- `libs/travelersbackpack.jar`

They are deliberately not bundled or redistributed. After setting up the dependencies, run `gradle build`. The build files are provided as a development starting point; they have **not** been executed in this environment, so verify source builds before distributing locally compiled artifacts.

## Implementation notes

The client-side recipe guide represents the backpack recipe as a vanilla-shaped **display entry only**. It does not replace the actual crafting recipe. The adapter sits in Cinematic Interactions' client package to access its package-private guide entry type. This is intentionally narrow, but it means an upstream internal refactor could require a new version of this addon.

See `TESTING.md` for the tested behavior and outstanding coverage.
