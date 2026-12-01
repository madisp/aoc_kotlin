plugins {
  kotlin("jvm")
}

dependencies {
  implementation(files(project.rootDir.resolve("z3/com.microsoft.z3.jar")))
  testImplementation(libs.bundles.test)
}
