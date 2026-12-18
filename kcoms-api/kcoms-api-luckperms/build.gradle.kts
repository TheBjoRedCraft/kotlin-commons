plugins {
    kotlin("jvm") version "2.4.20"
}

dependencies {
    api(projects.kcomsApi.kcomsApiCommon)
    compileOnlyApi("net.luckperms:api:5.5")
}