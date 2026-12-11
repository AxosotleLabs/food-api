plugins {
    id("dev.kikugie.stonecutter")
    id("net.neoforged.moddev") version "2.0.148" apply false
    id("net.neoforged.moddev.legacyforge") version "2.0.148" apply false
    id("net.fabricmc.fabric-loom-remap") version "1.19.4" apply false
    id("net.fabricmc.fabric-loom") version "1.19.4" apply false
}

stonecutter active "1.21.1-neoforge"

stonecutter parameters {
    val loader = current.project.substringAfterLast('-')
    constants.match(loader, "fabric", "neoforge", "forge")
    constants["overflowingbars"] = eval(current.version, ">=1.21 <26")

    replacements.string(eval(current.version, ">=1.21.11")) {
        replace("ResourceLocation", "Identifier")
    }
    replacements.regex(eval(current.version, ">=26.1")) {
        replace("\\bGuiGraphics\\b", "GuiGraphicsExtractor", "\\bGuiGraphicsExtractor\\b", "GuiGraphics")
    }

    files.disable(loader != "fabric", "net/axosotle/food_api/fabric/**", "net/axosotle/food_api/mixin/fabric/**")
    files.disable(loader != "neoforge", "net/axosotle/food_api/neoforge/**", "net/axosotle/food_api/mixin/neoforge/**")
    files.disable(loader != "forge", "net/axosotle/food_api/forge/**", "net/axosotle/food_api/mixin/forge/**")
    files.disable(!eval(current.version, ">=1.21 <26"), "net/axosotle/food_api/compat/OverflowingBarsCompat.java")
    files.disable(!eval(current.version, ">=1.21"), "net/axosotle/food_api/mixin/OffsetsCacheMixin.java")
}

tasks.register("buildAll") {
    group = "build"
    description = "Builds the mod for every Minecraft version and loader into dist/."
    dependsOn(stonecutter.versions.map { ":${it.project}:build" })
}
