package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

data class PlainSummary(val title: String) { // data class: 값을 담는 용도의 클래스 (toString, equals 등을 자동 생성)
    companion object { // companion object: 클래스 이름으로 호출하는 함수를 모아두는 곳 (Java의 static과 비슷)
        // 기본 형태에서 Java 호출자는 Companion을 통해 이 함수를 사용한다.
        fun of(title: String): PlainSummary = PlainSummary(title) // 제목을 받아 PlainSummary 객체를 만들어 반환
    }
}

// Java에서 외부에 보이는 제목 접근자를 title()로 만든다.
@JvmRecord // Java의 record 형태로 컴파일하라는 표시 (getTitle() 대신 title() 사용)
data class BridgeSummary(val title: String) { // 제목 하나를 가진 data class
    companion object { // 클래스 이름으로 호출하는 함수 모음
        // Java에서 BridgeSummary.of(...)로 호출할 수 있도록 정적 메서드도 생성한다.
        @JvmStatic // Companion 없이 Java의 진짜 static 메서드로 만들어 준다
        fun of(title: String): BridgeSummary = BridgeSummary(title) // 제목을 받아 객체 생성
    }
}

class GreetingComposer { // 인사말을 만드는 클래스
    // 기본값이 있는 뒤쪽 prefix를 생략한 Java용 message(name) 호출을 만든다.
    @JvmOverloads // 기본값 인자를 뺀 버전의 메서드도 Java용으로 추가 생성한다
    fun message(name: String, prefix: String = "안녕하세요"): String = // prefix를 안 넘기면 기본값 "안녕하세요" 사용
        "$prefix, $name" // 문자열 템플릿으로 "인사말, 이름" 형태를 만든다
}

fun main() { // 프로그램 시작점
    val legacy = LegacyLabel(null) // Java로 만든 LegacyLabel 클래스를 Kotlin에서 그대로 사용 (null 전달)
    // Java가 null을 돌려줄 수 있으므로 Kotlin에서 String?로 받아 처리한다.
    val text: String? = legacy.text // Java의 getText()를 프로퍼티처럼 legacy.text로 읽는다
    println("Java에서 받은 값=${text ?: "값 없음"}") // null이면 "값 없음" 출력
    println("Java 정적 메서드=${LegacyLabel.prefix()}") // 객체 없이 클래스 이름으로 Java static 메서드 호출 -> Java
    println("일반 DTO를 Java에서 읽기=${BridgeCaller.readPlain()}") // Java 코드가 PlainSummary를 읽은 결과 -> 원두
    println("record DTO를 Java에서 읽기=${BridgeCaller.read()}") // Java 코드가 BridgeSummary를 읽은 결과 -> 커피
    println("Java에서 기본 인자 생략=${BridgeCaller.defaultGreeting()}") // Java에서 prefix 없이 호출 -> 안녕하세요, shop01
}
