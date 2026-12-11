# Food API

A small library that turns vanilla hunger into player attributes: hunger capacity, drain speed, natural regeneration and the food bar icons can be changed by other mods, commands and datapacks.

## Versions

| Minecraft | Loaders |
|---|---|
| 1.20.1 | Forge, Fabric |
| 1.21.1, 1.21.2–1.21.3, 1.21.4, 1.21.5, 1.21.6–1.21.8, 1.21.9–1.21.10, 1.21.11 | NeoForge, Fabric |
| 26.1.2, 26.2, 26.3 | NeoForge, Fabric |

Optional compat: AppleSkin (all versions), Overflowing Bars (1.21.x).

## API

### Attributes

| Attribute | ID | Default | Range |
|---|---|---|---|
| Max hunger | `food_api:max_hunger` | `20` | `1` – `100` |
| Hunger rate | `food_api:hunger_rate` | `1.0` | `0.0` – `10.0` |
| Slow regen threshold | `food_api:slow_regen_threshold` | `18` | `0` – `100` |
| Fast regen threshold | `food_api:fast_regen_threshold` | `20` | `0` – `100` |
| Slow regen speed | `food_api:slow_regen_speed` | `1.0` | `0.0` – `10.0` |
| Fast regen speed | `food_api:fast_regen_speed` | `1.0` | `0.0` – `10.0` |

All attributes are synced to the client.

- `max_hunger` sets the food capacity. Every 20 points add a row above the bar, up to 5 rows, and saturation is capped at the same value.
- `hunger_rate` is a drain multiplier: `0` disables drain, `2` drains twice as fast.
- `slow_regen_threshold` is the food level from which the player heals 1 HP every 4 seconds, like vanilla at 18.
- `fast_regen_threshold` is the food level from which saturation heals the player every half second, like vanilla at 20.
- Thresholds above `max_hunger` are clamped to it, so a full bar always regenerates.
- `slow_regen_speed` and `fast_regen_speed` multiply how often healing happens: `2` heals twice as often, `0` disables that kind of regeneration. Food spent per healed HP stays the same as vanilla.

From a command:

```
/attribute @s food_api:max_hunger base set 40
/attribute @s food_api:hunger_rate base set 0.5
```

From code:

```java
player.getAttribute(AttributeRegistries.MAX_HUNGER).setBaseValue(40);
player.getAttribute(AttributeRegistries.HUNGER_RATE).setBaseValue(0.5);
player.getAttribute(AttributeRegistries.SLOW_REGEN_THRESHOLD).setBaseValue(30);
player.getAttribute(AttributeRegistries.FAST_REGEN_SPEED).setBaseValue(2);
```

On 1.20.1 the fields are suppliers, use `AttributeRegistries.MAX_HUNGER.get()`.

Reading the current values:

```java
int maxFood = HungerUtil.getMaxFood(player);
double rate = HungerUtil.getHungerRate(player);
int slowThreshold = HungerUtil.getSlowRegenThreshold(player);
int fastThreshold = HungerUtil.getFastRegenThreshold(player);
double slowSpeed = HungerUtil.getSlowRegenSpeed(player);
double fastSpeed = HungerUtil.getFastRegenSpeed(player);
```

### Food icons

Without Overflowing Bars every row uses vanilla icons. With it the rows are drawn over the first one and use built-in green, aqua, purple and pink icons, the Hunger effect keeps vanilla icons. Register a provider on the client to replace them. Providers are checked from the highest priority down, returning `null` passes the icon to the next one, and vanilla is used last.

```java
FoodIconRegistry.register(ResourceLocation.fromNamespaceAndPath("mymod", "icons"), 10, (player, iconIndex, row, type) -> switch (type) {
    case FULL -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_full");
    case HALF -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_half");
    case EMPTY -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_empty");
    default -> null;
});
```

- `iconIndex` is the slot in the row, `0` is the rightmost.
- `row` is `0` for the bottom row and goes up to `4`.
- The returned id is a GUI sprite (`assets/mymod/textures/gui/sprites/hud/food_full.png`).
- On 1.21.11 and newer use `Identifier` instead of `ResourceLocation`.
- On 1.20.1 there are no GUI sprites: return the full path of a 9x9 texture, e.g. `new ResourceLocation("mymod", "textures/gui/food_full.png")`.

Register from client setup: `FMLClientSetupEvent` on Forge and NeoForge, `ClientModInitializer` on Fabric.

Icon types:

| Type | Used for |
|---|---|
| `EMPTY`, `HALF`, `FULL` | Normal food icons |
| `EMPTY_HUNGER`, `HALF_HUNGER`, `FULL_HUNGER` | Icons while the Hunger effect is active |
| `HALF_OVERLAY`, `FULL_OVERLAY` | Upper rows drawn over the first, Overflowing Bars only |
| `SATURATION` | Saturation overlay texture, AppleSkin only |

### Dependency

Food API is built per loader and version, add the jar for your target as a compile dependency, for example through the Modrinth maven:

```groovy
repositories {
    maven { url = 'https://api.modrinth.com/maven' }
}

dependencies {
    compileOnly "maven.modrinth:food-api:<version>"
}
```

Declare `food_api` as a dependency in your mod metadata.

## Building

```
./gradlew buildAll
```

Jars for every version end up in `dist/`. A single target: `./gradlew :1.21.1-neoforge:build`. The project uses Stonecutter, switch the version shown in the IDE with `./gradlew "Set active project to 1.21.11-fabric"`.

## License

MPL-2.0. Made by AxoLabs.
