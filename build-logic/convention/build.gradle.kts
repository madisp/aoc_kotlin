plugins {
  `kotlin-dsl`
}

group = "pink.madis.aoc.buildlogic"

java {
  sourceCompatibility = JavaVersion.VERSION_25
  targetCompatibility = JavaVersion.VERSION_25
}

dependencies {
  implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))

  compileOnly(libs.gradle.jmh)
}

gradlePlugin {
  plugins {
    register("puzzleConvention") {
      id = "pink.madis.aoc-puzzles"
      implementationClass = "PuzzleConvention"
    }
  }
}
