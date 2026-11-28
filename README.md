# Cinematic Backpack Compat

A small Fabric compatibility addon for **Cinematic Interactions** and **Traveler's Backpack**.

Cinematic Interactions normally excludes Traveler's Backpack's custom shaped recipes from its cinematic crafting preview and recipe guide. This addon lets those recipes reach the existing cinematic system and displays them in the recipe guide. Crafting stays with Minecraft and Traveler's Backpack; the addon adds no items, recipes, commands, or configuration.

## Downloads and compatibility

Two separate JARs are supplied. Install **only the one matching your Minecraft version**.

| Minecraft | Fabric Loader | Cinematic Interactions | Traveler's Backpack | Status |
| --- | --- | --- | --- | --- |
| 26.2 | 0.20.1 | 0.18.30 | 11.3.4 | Singleplayer tested |
| 26.3 | 0.20.1 | 0.18.30 | 11.4.3–11.4.x (below 11.5.0) | 11.4.3 and 11.4.6 tested in singleplayer |

Java 25 or newer is required. Dedicated-server multiplayer has **not** been tested. The addon is unofficial and is not affiliated with either original project.

Because the patch uses Cinematic Interactions internals, later versions of that mod may require a compatibility update. The 26.3 build accepts Traveler's Backpack versions from 11.4.3 up to (but not including) 11.5.0. Version acceptance is not a guarantee of compatibility with untested releases. Other mod updates may require further changes.

## Build from source

The two builds share one Java source tree. The default `gradle.properties` targets 26.3 with Traveler's Backpack 11.4.3 as the lower bound. For 26.2, set `minecraft_version=26.2` and `travelersbackpack_version=11.3.4` and change `fabric.mod.json`'s Traveler's Backpack dependency to the exact `11.3.4` requirement before building. This source snapshot tracks the 26.3 v1.0.1 release; it is not a preconfigured 26.2 release source. Use Java 25 and a compatible Gradle installation.

Before building, place the original matching dependency JARs at:

- `libs/cinematic.jar`
- `libs/travelersbackpack.jar`

They are deliberately not bundled or redistributed. After setting up the dependencies, run `gradle build`. The build files are provided as a development starting point; they have **not** been executed in this environment, so verify source builds before distributing locally compiled artifacts.

## Implementation notes

The client-side recipe guide represents the backpack recipe as a vanilla-shaped **display entry only**. It does not replace the actual crafting recipe. The adapter sits in Cinematic Interactions' client package to access its package-private guide entry type. This is intentionally narrow, but it means an upstream internal refactor could require a new version of this addon.

See `TESTING.md` for the tested behavior and outstanding coverage.


## 26.3 compatibility maintenance

The 26.3 beta.2 build requires Traveler's Backpack >=11.4.3 and <11.5.0. The existing patch is unchanged; test new upstream releases in-game before claiming them verified. Dedicated multiplayer remains untested.
