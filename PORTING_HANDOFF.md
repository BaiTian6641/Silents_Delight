# Silent's Delight — NeoForge 1.21.1 Port Handoff

**Status:** awaiting-pack-testing  
**Date:** 2026-04-23  
**Upstream:** https://github.com/Scouter456/Silents_Delight (1.20.1 Forge)  
**Target:** NeoForge 21.1.227 / MC 1.21.1 / Java 21  
**Output jar:** `build/libs/silentsdelight-1.0.0+neoforge.1.21.1.jar` (~97 KiB)  
**Deployed to:** `C:\Users\weyst\Documents\mc\.minecraft\versions\1.21.1-NeoForge_21.1.227\mods\`

## Summary

Deep Dark / Warden food addon for Farmer's Delight. Adds 21 foods, a Sculk Catalyst Pie block that drops XP into the pie on nearby mob kills, a Plated Warden Heart feast, and a `WARDENS_SENSE` mob effect that — via a `ServerPlayer` mixin — hides the player from Warden vibration detection for the effect's duration.

All core gameplay is ported. The only upstream feature intentionally omitted is the client-side circle outline rendering around detected vibration entities (cosmetic only; the VertexConsumer API was rewritten in 1.21.1 and a direct port would be a disproportionate effort for a visual flourish).

## Runtime deps required

- `minecraft` 1.21.1
- `neoforge` 21.1.x
- `farmersdelight` 1.21.1 (tested against curse.maven `farmers-delight-398521:6917256`)

## Migration map (upstream class → 1.21.1 resolution)

| Upstream (1.20.1) | 1.21.1 outcome |
|---|---|
| `KelpRollItem` (FD) | replaced with `ConsumableItem(props, false)` (same tooltip suppression) |
| Custom `PieBaseBlockEntity` + `PieBlock` | replaced by extending FD's `PieBlock` + implementing `EntityBlock` |
| Custom `FeastBaseEntityBlock` | dropped (dead code — upstream never used it) |
| `RenderLayerRegistration` + `ClientSetup` | dropped (render translucent/cutout setup is now data-driven in 1.21.1) |
| `GameEventListener.Holder<T>` | renamed to `GameEventListener.Provider<T>` |
| `handleGameEvent(ServerLevel, GameEvent, Context, Vec3)` | new sig: `(ServerLevel, Holder<GameEvent>, Context, Vec3)` |
| `LivingEntity.getExperienceReward()` | new sig: `getExperienceReward(ServerLevel, Entity)` |
| `FoodProperties.Builder.meat()` | removed — strip all calls |
| `FoodProperties.Builder.saturationMod(f)` | renamed `saturationModifier(f)` |
| Forge `MinecraftForge.EVENT_BUS` | NeoForge `NeoForge.EVENT_BUS` |
| Forge `@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)` | NeoForge `@EventBusSubscriber(bus=EventBusSubscriber.Bus.MOD)` (both Bus and bus attribute are deprecated in 21.1.x but still work) |
| Forge packet system | NeoForge payload API (`CustomPacketPayload`, `RegisterPayloadHandlersEvent`, `PacketDistributor.sendToPlayer`) |
| `@Mod(MODID)` with `FMLJavaModLoadingContext.get().getModEventBus()` | `@Mod(MODID)` + injected `IModEventBus` ctor parameter |
| Forge `CriteriaTriggers.register` via reflection | plain `net.minecraft.advancements.CriteriaTriggers.register(id, trigger)` |

## Known gotchas

1. **BOM trap:** PowerShell 5.1 `Set-Content -Encoding UTF8` writes a UTF-8 BOM. javac errors with `illegal character: '\ufeff'`. Use `[System.IO.File]::WriteAllText($p, $content, (New-Object System.Text.UTF8Encoding $false))`, or use the `create_file` / `multi_replace_string_in_file` tools directly.
2. **File overwrite pitfall:** `create_file` after a rapid `Remove-Item` sometimes appended instead of truncating. Verify with `Test-Path` returning False and inspect line count after writes.
3. **`EventBusSubscriber` deprecations** are just deprecation warnings, not errors — left in place to match upstream semantics. Future cleanup: migrate to plain listener registration in the mod constructor.

## Follow-up work

- Client outline rendering (VertexConsumer rewrite) — cosmetic only, not blocking.
- Pack-side runtime testing: verify (a) eating Heartburger actually lets you walk past a Warden in a sculk shrieker room, (b) Sculk Catalyst Pie consumes XP drops on mob kills in its radius, (c) Plated Warden Heart serves 2 meals (the overridden `getMaxServings`), (d) JEI shows all 21 items with correct effects/tooltips.

## Source layout

```
transplant-workdir/source-ports/silentsdelight/
├── build.gradle / settings.gradle / gradle.properties
├── src/main/
│   ├── java/com/scouter/silentsdelight/
│   │   ├── SilentsDelight.java           (mod entrypoint, DR registration)
│   │   ├── advancements/SDCriteriaTriggers.java
│   │   ├── blocks/                       (SDBlocks, SDBlockEntities, SculkCatalystPie, SculkCatalystPieEntity, WardenHeartBlock)
│   │   ├── creativetabs/SDTabs.java
│   │   ├── effects/                      (SDEffects, WardenSenseEffect)
│   │   ├── events/ClientEvents.java      (tick-only sound cue; outline render dropped)
│   │   ├── items/                        (SDItems, SDFoods)
│   │   ├── message/                      (EntityRenderOutlineMessage, SDMessages)
│   │   ├── mixin/PlayerMixin.java        (ServerPlayer vibration injector)
│   │   ├── player/                       (PlayerVibration, VibrationEntities)
│   │   └── setup/ModSetup.java           (common setup + payload registration)
│   └── resources/                        (128 files: textures, blockstates, models, lang, advancements, recipes, diet tags, FD loot modifiers, mixin config, mods.toml, pack.mcmeta)
```
