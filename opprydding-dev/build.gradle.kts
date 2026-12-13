plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spock.opprydding_dev.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)
    implementation(libs.cloud.sql.postgres.socket.factory)
    implementation(libs.sp.libs.logging)

    testImplementation(project(":sp-spock"))
    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(testFixtures(libs.sp.libs.postgres))
}
