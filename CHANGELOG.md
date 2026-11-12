## [3.0.12]

### Added
- Russian translation (thanks @shndrx!)
- Turkish translation (thanks @Zeynep!)

### Fixed
- Encasing not working on NeoForge.
- Transparency issues on NeoForge.
- Lighting issues with LambDynamicLights.

## [3.0.11]

### Changed
- Added a separate translation key for the Forge's menu.

### Fixed
- Crash on dedicated servers.

## [3.0.10]

### Fixed
- Bronze Pillar blocks not oxidizing.
- Forges not outputing recipes with components.
- RRV plugin not providing valid `Identifier`s.
- Crash on startup with newer versions of Create Fly.

## [3.0.9]

### Fixed
- Background not rendering in Forge screen.
- Shaped forging not working on NeoForge.

## [3.0.4]

### Added
- When Always a Bigger Fish is present, Steel Fishing Rods now work as baited rods.

### Fixed
- Steel Knives, Shears, and Fishing Rods now have a repair ingredient.

## [3.0.3]

### Fixed
- Load conditions on NeoForge.
- Shapeless forging recipes not showing up in EMI.
- Missing render type for Steel Ladders on NeoForge.
- Crash when the Forge runs out of fuel.

## [3.0.2]

### Fixed
- Crash opening creative inventory without Create on 1.21.1 NeoForge

## [3.0.0]

### Added
- Create has been made an optional dependency. With Create present, Steel and Bronze both have casing blocks, make use of Create recipes, and will use Create's connected textures system. Other functions of the mod will continue to work without Create present.
- The Alloy Forge: a new workstation used for crafting Steel and Bronze and Steel tools.
    - An optional datapack (enabled via the mod's config) makes Netherite require the Alloy Forge rather than Smithing Templates.
- Support for Fabric and NeoForge 26.1 and Fabric 1.21.1.
- Steel Spears (requires Backported Spears on 1.21.1) and Steel Nautilus Armor (26.1 exclusive)

### Fixed
- Steel Mesh Fence now properly requires Create Deco.