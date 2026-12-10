dependencies {
    "implementation"("tools.aqua:z3-turnkey:4.14.1")
}

// Z3 loads its native library via System.load, which Java 24+ warns about
tasks.withType<Test>().configureEach {
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}
