# Food API

A small library that turns vanilla hunger into player attributes: hunger capacity, drain speed and the food bar icons can be changed by other mods, commands and datapacks.

## Versions

| Minecraft | Loaders |
|---|---|
| 1.20.1 | Forge, Fabric |
| 1.21.1 | NeoForge, Fabric |
| 1.21.11 | NeoForge, Fabric |
| 26.1.2, 26.2, 26.3 | NeoForge, Fabric |

Optional compat: AppleSkin (all versions), Overflowing Bars (1.21.1 and 1.21.11).

## API

### Attributes

| Attribute | ID | Default | Range |
|---|---|---|---|
| Max hunger | `food_api:max_hunger` | `20` | `1` – `40` |
| Hunger rate | `food_api:hunger_rate` | `1.0` | `0.0` – `10.0` |

`max_hunger` above 20 adds a second row. `hunger_rate` is a drain multiplier: `0` disables drain, `2` drains twice as fast. Both are synced to the client.

From a command:

```
/attribute @s food_api:max_hunger base set 40
/attribute @s food_api:hunger_rate base set 0.5
```

From code:

```java
player.getAttribute(AttributeRegistries.MAX_HUNGER).setBaseValue(40);
player.getAttribute(AttributeRegistries.HUNGER_RATE).setBaseValue(0.5);
```

On 1.20.1 the fields are suppliers, use `AttributeRegistries.MAX_HUNGER.get()`.

Reading the current values:

```java
int maxFood = HungerUtil.getMaxFood(player);
double rate = HungerUtil.getHungerRate(player);
```

### Food icons

Register a provider on the client. Providers are checked from the highest priority down, returning `null` passes the icon to the next one, and vanilla is used last.

```java
FoodIconRegistry.register(ResourceLocation.fromNamespaceAndPath("mymod", "icons"), 10, (player, iconIndex, row, type) -> switch (type) {
    case FULL -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_full");
    case HALF -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_half");
    case EMPTY -> ResourceLocation.fromNamespaceAndPath("mymod", "hud/food_empty");
    default -> null;
});
```

- `iconIndex` is the slot in the row, `0` is the rightmost.
- `row` is `0` for the bottom row and `1` for the top one.
- The returned id is a GUI sprite (`assets/mymod/textures/gui/sprites/hud/food_full.png`).
- On 1.21.11 and newer use `Identifier` instead of `ResourceLocation`.
- On 1.20.1 there are no GUI sprites: return the full path of a 9x9 texture, e.g. `new ResourceLocation("mymod", "textures/gui/food_full.png")`.

Register from client setup: `FMLClientSetupEvent` on Forge and NeoForge, `ClientModInitializer` on Fabric.

Icon types:

| Type | Used for |
|---|---|
| `EMPTY`, `HALF`, `FULL` | Normal food icons |
| `EMPTY_HUNGER`, `HALF_HUNGER`, `FULL_HUNGER` | Icons while the Hunger effect is active |
| `HALF_OVERLAY`, `FULL_OVERLAY` | Second row drawn over the first, Overflowing Bars only |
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

Jars for every version end up in `dist/`. A single target: `./gradlew :neoforge-1.21.1:build`.

## License

MPL-2.0. Made by AxoLabs.
