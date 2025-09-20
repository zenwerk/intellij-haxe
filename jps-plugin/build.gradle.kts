import org.gradle.jvm.tasks.Jar

plugins {
  id("org.jetbrains.intellij.platform.module")
}

dependencies {
  implementation(project(":common"))
}

// Ensure the JPS jar has the exact name expected by IntelliJ: jps-plugin.jar
// This avoids versioned filenames like jps-plugin-<version>.jar which the IDE won't pick up.
tasks.named<Jar>("jar") {
  archiveBaseName.set("jps-plugin")
  archiveVersion.set("")
}
