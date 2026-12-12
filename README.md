# Diversity FarmLife Crops

> [!IMPORTANT]
> Requires [Diversity Core](https://github.com/n-wither/diversitycore).

A mod that adds 25+ new crops to Minecraft.

I want to collect a full set of different crops in my modpack but ended with tomatoes from 8 different mods, this is why I decided to make this mod, the one to rule them all.

Part of Diversity Mods & FarmLife Series.

**NOTE**: This mod only includes crops, seeds and blocks used to grow them. Cooked crops and other foods are introduced in [FarmLife Gourmet](https://github.com/N-Wither/diversity-farmlife-gourmet).

## Wild Crops

You can find wild crops in different biomes. From the main menu, go to
Mods → FarmLife Crops → Config → World Generation to change the generation
settings for all single-player worlds in this game instance.

Dedicated servers use their own `config/farmlifecrops-synced.toml`. The same
filename is kept for upgrades. To carry over a setting from a world's old
`syncedconfig/` override, copy its value into the global configuration.
Reopen the world or restart the server to apply changes.

Wild tea bushes grow in clusters of 3–6 mature bushes in new chunks in
`#c:is_plains` and `#c:is_forest` biomes. Set `teaBushWildChance` under
`[worldgen]` to control the chance of attempting a cluster per eligible
chunk. It defaults to `0.05`, accepts `0.0` through `1.0`, and `0.0` disables
wild tea bushes.

Vanilla and passion fruit vines grow on the sides of logs in new chunks in
`#minecraft:is_jungle` biomes. They can also take the place of vanilla vines
attached to those logs. A successful roll can place up to four vines per crop
in the chunk. Grapes and kiwifruit hang below oak leaves in
`#minecraft:is_forest` biomes. Jungle and oak saplings can also grow their
respective vines in any biome when flowers are within two blocks horizontally
and one block vertically of the sapling.

Under `[worldgen]`, set `<crop>WildChance` for new chunks and
`<crop>SaplingChance` for trees grown from saplings. The crop prefixes are
`vanilla`, `passionFruit`, `grape`, and `kiwifruit`. The wild defaults per
eligible new chunk are `0.50` for vanilla and passion fruit, and `0.25` for
grape and kiwifruit. The sapling chance defaults to `0.05` per eligible tree
for all four crops. Set any chance to `0.0` to disable that crop's generation
for that source. Values accept `0.0` through `1.0`.

Wild dragon fruit grows in groups of 4–12 on the sides of logs or sandstone
blocks in new chunks in `#c:is_savanna` and `#c:is_desert` biomes. Set
`dragonFruitWildChance` under `[worldgen]` to control the chance of attempting
a group per eligible chunk. It defaults to `0.50`, accepts `0.0` through
`1.0`, and `0.0` disables wild dragon fruit.

Wild cherry trees use the `#c:primary_wood_type/cherry` biome tag and mango
trees use `#minecraft:is_jungle`. Apple, lemon, peach, and orange trees use
`#farmlifecrops:has_temperate_trees`, which includes `#minecraft:is_forest`.
Each fruit tree has its own `<fruit>TreeWildChance` setting under `[worldgen]`.
It defaults to `0.20` and controls the chance of attempting one placement
for that species in an eligible new chunk. Values range from `0.0` to `1.0`.
Set a value to `0.0` to disable that species' natural generation.

## Development

Run `.\gradlew.bat runData` after changing content declarations or translations,
then `.\gradlew.bat build` to package the generated resources.
Translations live in `src/main/translations/<locale>.json`; English crop and
item names are declared in Java and merged during data generation.

Place crop strips in `src/main/resources/assets/farmlifecrops/textures/block/atlas`.
Every PNG must have dimensions n x 8n (for example, 16x128 or 32x256), with
eight square growth stages arranged top to bottom. `processResources`
automatically runs `splitCropTextures`, producing `<name>_stage0.png` through
`<name>_stage7.png` under `build/generated/resources/crops/assets/farmlifecrops/textures/block`.
Subdirectories are preserved. Transparency and original resolution are retained.
Adding a PNG requires no Gradle changes; deleting or renaming it removes its
obsolete generated slices on the next run. Invalid dimensions fail the build.
Replace the source strips to update textures; do not edit generated slices.
New crop declarations still require `runData` to generate models and translations.

## Credits

Item textures by [Glionox](https://glionox.itch.io/items16).

Crop block textures by me, inspired by Glionox's work.
