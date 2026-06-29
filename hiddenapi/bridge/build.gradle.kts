plugins { `java-library` }

dependencies { compileOnly(projects.hiddenapi.stubs) }

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}
