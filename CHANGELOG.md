# Changelog

All notable changes to this project will be documented here.

## [1.1.5.2+neoforge-mc-26.1.2] - 2026-05-24
### Added
- Japanese translation (ja_jp) - thanks hamu6251ren0725-hue!

## [1.1.5.3+neoforge-mc-26.1.2] - 2026-05-24
### Bug fix
- Fixed shift-clicking items into a crate deleting them instead of merging with an existing stack of the same item.

## [1.1.5.4+neoforge-mc-26.1.2] - 2026-05-26
### Fixed
- Fallback recipe for planters, raised beds and crates

## [1.1.5.5+neoforge-mc-26.1.2] - 2026-06-04
### Maint
- Version bump

## [1.2.0+neoforge-mc26.1.2] - 2026-06-12
### Changed
- Compatibility layer is now fully data-driven. Seeds, saplings, soils, fertilizers and their values are defined via recipes and NeoForge datamaps — fully packdev-accessible via datapacks or KubeJS.
### Added
- Tooltip injection on all valid soil blocks and fertilizers showing their planter growth modifiers

## [1.2.1+neoforge-mc26.1.2] - 2026-06-14
### Performance
- Planters and raised beds no longer scan the full recipe list every tick. Recipe lookups are now cached per seed item and invalidated on datapack reload, reducing server tick time significantly at scale
- Valid soil items are now cached per datapack revision, eliminating repeated recipe scans on inventory interaction
- Block update packets now only fire on growth stage change instead of every second per planter
- Output item transfer now runs only on harvest instead of every tick

## [1.2.2+neoforge-mc26.1.2] - 2026-06-16
### Added
- New compat API for planters and raised beds: `PlanterProcessingTimeEvent`, `PlanterPreHarvestEvent`, `PlanterPostHarvestEvent` (in `com.misterd.agritechtwo.integration`). Allows other mods to read/modify seed stats, override growth time, and adjust harvest output via NeoForge events. Fired by the planter and raised beds
- `PlanterPreHarvestEvent` writes the returned seed back into the planter's seed slot, allowing persistent stat changes on the planted seed itself without needing to cycle harvested seeds back through the output
### Removed
- Removed the `/agritechtwo reload` command as it no longer makes sense nor works with the new data-driven approach

## [1.2.2.1+neoforge-mc26.1.2] - 2026-06-16
### Fixed
- Fixed data components (NBT) being stripped from items when extracted through menus or scaled through yield modifiers

## [2.0.0+neoforge-mc26.2] - 2026-06-19
- Port to 26.2

## [2.0.0.1+neoforge-mc26.2] - 2026-06-20
### Updated
- Updated JEI and Jade

## [3.0.0.2+neoforge-mc26.2] - 2026-06-24
### Fixed
- Made it so MA farmlands can't be downgraded in the planter

## [3.0.0.3+neoforge-mc26.2] - 2026-07-07
### Added
- Added Biomes O' Plenty, Oh The Biomes We've Gone, Regions Unexplored, and Silent's Gems compatibility

## [3.0.0.4+neoforge-mc26.2] - 2026-08-29
### Added
- New terracotta planters (all 17 variants)
- New vanilla crops compatability: all coral, short grass, and ferns

### Changed

- Updated basic planters' recipes to be less annoying 

## [4.0.0.0+neoforge-mc26.3] - 2026-09-22
- Port to 26.3

## [4.0.0.2+neoforge-mc26.3] - 2026-09-22
### Hotfix
- Textures fixed
- Recipes working again

## [4.0.0.3+neoforge-mc26.3] - 2026-11-24
### Fixed
- Items can no longer be placed by hand into the Planter's output slots
- Clicking a progress bar to view recipes no longer crashes the game when JEI isn't installed
- Fixed planters stalling when output is full

## [4.0.0.4+neoforge-mc26.3] - 2026-11-24
### Fixed
- Fixed Croptopia tea and coffee drops

## [5.0.0.0+neoforge-mc26.3] - 2026-12-15
- Port to 26.4

## [5.1.0.1+neoforge-mc-26.4.1] - 2026-12-31
### Fixed
- Fixed broken recipe IDs for Biomes O' Plenty and Oh The Biomes We've Gone
- Mystical Agradditions crops now only load when Mystical Agradditions is installed
- Merged the Biomes O' Plenty maple recipes into one
- Removed the missing carved edelwood log drop
### Removed
- Removed the Biomes O' Plenty rainbow birch recipe
