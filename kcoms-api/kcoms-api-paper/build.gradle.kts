plugins {
    kotlin("jvm") version "2.4.20"
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    api(projects.kcomsApi.kcomsApiCommon)
    api(projects.kcomsApi.kcomsApiLuckperms)
    api("io.papermc.paper:paper-api:26.3.build.+")
    api("org.incendo:cloud-paper:2.0.2-SNAPSHOT")
    api("org.incendo:cloud-kotlin-coroutines:2.0.0")
    api("org.incendo:cloud-kotlin-extensions:2.0.0")

    api("com.github.shynixn.mccoroutine:mccoroutine-folia-api:2.23.0")
    api("com.github.shynixn.mccoroutine:mccoroutine-folia-core:2.23.0")
}