package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

fun cleanWithIf(raw: String?): String? { // String?: null이 들어올 수 있는 문자열. 반환도 null 가능
    val found = raw ?: return null // raw가 null이면 바로 null을 반환하고 함수를 끝낸다 (엘비스 연산자)
    // 앞뒤 공백을 제거한 새 문자열을 만든 뒤 비었는지 확인한다.
    val trimmed = found.trim() // trim(): 앞뒤 공백을 지운 새 문자열을 만든다 (원본은 그대로)
    if (trimmed.isEmpty()) { // 공백을 지웠더니 글자가 하나도 없는지 확인
        return null // 빈 문자열이면 "값 없음"의 뜻으로 null 반환
    }
    return trimmed // 값이 남아 있으면 정리된 문자열을 반환
}

fun cleanOptional(raw: String?): String? = // 위 함수와 같은 일을 한 줄로 이어 쓴 버전
    // null이면 뒤를 건너뛰고, 값이 있어도 정리 뒤 비었다면 null을 반환한다.
    raw?.trim()?.takeIf { it.isNotEmpty() } // ?.는 null이 아닐 때만 실행, takeIf는 조건이 참이면 자기 자신, 거짓이면 null

fun main() { // 프로그램 시작점
    val inputs = listOf(null, "", "   ", "  shop01  ") // 테스트용 입력 4가지 (null, 빈 문자열, 공백만, 앞뒤 공백 있는 값)
    inputs.forEach { raw -> // 목록의 요소를 하나씩 꺼내 raw라는 이름으로 사용
        println("입력=[$raw], 단계형=${cleanWithIf(raw)}, 연결형=${cleanOptional(raw)}") // 두 방식의 결과를 나란히 출력
    }
    val original = "  shop01  " // 공백이 붙은 원본 문자열
    cleanOptional(original) // 정리 함수를 호출하지만 결과를 저장하지 않는다
    println("원본 유지=[$original]") // 문자열은 바뀌지 않으므로 공백이 그대로 남아 있다
    println("takeUnless 공백=${"   ".takeUnless { it.isBlank() }}") // takeUnless는 takeIf의 반대: 조건이 거짓이면 자기 자신, 참이면 null -> null
}
