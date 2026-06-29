plugins { alias(libs.plugins.agp.lib) }

android {
    namespace = "org.matrix.vector.dex2oat"

    androidResources { enable = false }

    externalNativeBuild { cmake { path("src/main/cpp/CMakeLists.txt") } }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}
