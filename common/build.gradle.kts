import org.gradle.jvm.tasks.Jar

plugins {
    id("org.jetbrains.intellij.platform.module")
}

// Ensure the 'common' jar has a stable name referenced by plugin.xml: common.jar
tasks.named<Jar>("jar") {
    archiveBaseName.set("common")
    archiveVersion.set("")
}
