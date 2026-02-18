plugins {
    java
}
tasks.wrapper {
    gradleVersion = "9.3.1"
    distributionType = Wrapper.DistributionType.BIN
}
sourceSets {
    create("variant1"){
        java {
            srcDirs(layout.projectDirectory.dir("src/main"))
        }
    }
}
tasks.register<Jar>("variant1Jar"){
    from(sourceSets.named("variant1").get().output)
    this.archiveClassifier.set("variant1")
}
tasks.named("assemble") {
    dependsOn(tasks.withType<Jar>())
}