plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spock.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.flyway.database.postgresql)
    implementation(libs.hikaricp)
    implementation(libs.postgresql)
    implementation(libs.kotliquery)
    implementation(libs.sp.libs.logging)

    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(testFixtures(libs.sp.libs.postgres))
}
