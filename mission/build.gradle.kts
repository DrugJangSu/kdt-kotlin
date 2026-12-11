plugins {
    // 최상위 프로젝트가 선언한 Kotlin 플러그인 버전을 사용한다.
    kotlin("jvm")
}
repositories {
    mavenCentral()
}
kotlin {
    jvmToolchain(21)
}
dependencies {
    // 미션 코드에서 본문 프로젝트의 공개 타입과 함수를 사용할 수 있게 한다.
    implementation(project(":"))
}