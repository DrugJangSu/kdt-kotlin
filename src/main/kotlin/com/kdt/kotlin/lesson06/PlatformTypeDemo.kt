package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

fun safeLength(label: LegacyLabel): Int? { // Java 클래스 LegacyLabel을 받아 글자 수를 구하는 안전한 함수
    val text: String? = label.text // Java 값은 null일 수 있으니 String?(null 허용)으로 받는다
    // Java에서 값이 오지 않으면 길이도 null로 돌려준다.
    return text?.length // text가 null이 아닐 때만 length를 읽고, null이면 null 반환
}

fun unsafeLength(label: LegacyLabel): Int { // null 가능성을 무시하고 받는 위험한 함수
    // Java의 null 정보를 확정할 수 없어 컴파일은 되지만 실제 값이 null일 수 있다.
    val text: String = label.text // Java에서 온 값(플랫폼 타입)을 null 불가 String으로 받아도 컴파일은 통과한다
    return text.length // text가 실제로 null이면 여기서 NullPointerException 발생
}

fun main() { // 프로그램 시작점
    println("정상 문자열 길이=${safeLength(LegacyLabel("원두"))}") // "원두"는 2글자 -> 2
    println("null을 허용해 받은 결과=${safeLength(LegacyLabel(null))}") // null을 안전하게 처리해 null 출력
    try { // 예외가 날 수 있는 코드를 감싼다
        unsafeLength(LegacyLabel(null)) // null을 String으로 받으므로 NullPointerException 발생
    } catch (ex: NullPointerException) { // null 때문에 생긴 예외를 여기서 처리
        println("null을 String으로 받아 실행 중 실패") // 프로그램이 멈추지 않고 안내 문구 출력
    }
}
