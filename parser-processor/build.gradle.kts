plugins {
    kotlin("jvm")
}

dependencies {
  implementation(libs.ksp.api)
}



java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(23)
    vendor = JvmVendorSpec.AZUL
  }
}

