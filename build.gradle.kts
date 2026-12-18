plugins {
    kotlin("jvm") version "2.4.21"
}
repositories {
    mavenCentral()
}
kotlin {
    jvmToolchain(21)
}
dependencies {
    // 본문 main에서 실행하는 launch, delay, async가 들어 있는 라이브러리다.
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    // 가상 시간으로 기다림을 확인하는 runTest는 테스트에서 사용한다.
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    testImplementation("org.junit.jupiter:junit-jupiter:6.0.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.0.3")
}
tasks.test {
    // Gradle의 test가 JUnit Jupiter 테스트를 찾을 수 있도록 설정한다.
    useJUnitPlatform()
}