plugins {
    id("com.possible-triangle.neoforge")
}

neoforge {
    dependOn(project(":core"))
    dependOn(project(":common"))
}

dependencies {
    modRuntimeOnly(pack.neoforge.modrinth.freecam)
}
