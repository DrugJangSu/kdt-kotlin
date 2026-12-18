plugins {
    kotlin("jvm")
}
repositories {
    mavenCentral()
}
kotlin {
    jvmToolchain(21)
}
dependencies {
    // 미션에서 공개된 본문 타입을 사용할 수 있게 한다.
    implementation(project(":"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    // 미션 테스트 모듈에도 runTest와 JUnit이 필요하다.
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    testImplementation("org.junit.jupiter:junit-jupiter:6.0.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.0.3")
}
tasks.test {
    useJUnitPlatform()
}