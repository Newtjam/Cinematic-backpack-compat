# Test coverage

## Minecraft 26.3 — v1.0.1

- Traveler's Backpack **11.4.3**: user reported compatibility working in singleplayer.
- Traveler's Backpack **11.4.6**: user reported compatibility working in singleplayer, including the newer update.
- Existing compatibility functionality: cinematic crafting, searchable backpack recipe guide and smithing upgrades were previously confirmed working in singleplayer.
- Traveler's Backpack **11.4.4**, **11.4.5** and later 11.4.x releases are allowed by the dependency range but have not been individually verified.

## Minecraft 26.2 — previous release

- Cinematic crafting previews and recipe guide entries tested in singleplayer.
- Backpack crafting and tier upgrades worked and preserved stored items.

## Not verified

- Dedicated-server multiplayer.
- Behavior after future upstream changes to cinematic crafting internals.
- Reproducible Gradle build from this source snapshot; the publicly tested JAR was previously packaged without a fully verified source build.

The v1.0.1 source update changes version metadata and documentation, not the Java compatibility logic.
