plugins {
    id("com.possible-triangle.fabric")
}

fabric {
    dependOn(project(":core"))
    dependOn(project(":common"))
}

loom {
    log4jConfigs.from(file("log4j.xml"))

    runs {
        val client = getByName("client")
        remove(client)

        for (i in 1..3) {
            register("client-$i") {
                inherit(client)
                displayName = "Fabric Client $i"
                runDirectory = file("run/$i")
            }
        }
    }
}

dependencies {
    modRuntimeOnly(pack.fabric.modrinth.cloth.config)
    modRuntimeOnly(pack.fabric.modrinth.freecam)
}
