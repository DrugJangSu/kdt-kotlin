plugins {
    // 이 프로젝트의 .kt 파일을 컴파일할 Kotlin 플러그인 버전이다.
    kotlin("jvm") version "2.4.21"
}
repositories {
    mavenCentral()
}
kotlin {
    // 컴파일에 사용할 JDK를 21로 맞춘다.
    jvmToolchain(21)
}