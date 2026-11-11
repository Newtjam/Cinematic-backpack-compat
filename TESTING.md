# Test coverage

## Confirmed by in-game testing

- Minecraft 26.2 and 26.3 with the matching Fabric mods launch successfully.
- Cinematic crafting previews show Traveler's Backpack outputs.
- Backpack variants appear in the cinematic recipe guide, including search and the have-materials filter.
- Backpacks can be crafted and collected.
- Tier upgrades work via the cinematic smithing table.
- A backpack keeps its stored items after upgrading (tested in 26.2).

## Not yet tested

- Dedicated-server multiplayer.
- Behavior when either upstream mod changes its internal recipe handling.
- Independently compiled JARs from the supplied Gradle source (the release binary classes are preserved from the in-game-tested builds).

Note: The user reported the 26.3 version working correctly; not every 26.2 subtest was separately documented for 26.3.
