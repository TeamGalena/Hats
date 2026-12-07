plugins {
    id("com.possible-triangle.forge")
}

forge {
    enableMixins()

    dependOn(project(":core"))
    dependOn(project(":common"))
}

dependencies {
    modRuntimeOnly(pack.forge.modrinth.freecam)
}
