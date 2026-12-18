plugins {
    kotlin("jvm") version "2.4.20"
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    api(projects.kcomsApi.kcomsApiCommon)
    api(projects.kcomsApi.kcomsApiLuckperms)
    api("com.velocitypowered:velocity-api:4.3.2-SNAPSHOT")
    annotationProcessor("com.velocitypowered:velocity-api:4.3.2-SNAPSHOT")
}