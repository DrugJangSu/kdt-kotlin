package com.kdt.kotlin.lesson05

fun safeLength(text: String?): Int? =
    // 안전한 호출 때문에 text가 null인 경우에는 람다를 실행하지 않는다.
    text?.let { value -> value.length }

fun plainLength(text: String?): Int =
    // 일반 호출은 text가 null이어도 람다에 그 값을 전달한다.
    text.let { value ->
        println("일반 let에 null 전달=${value == null}")
        value?.length ?: 0
    }

fun lookupName(loginId: String?, names: Map<String, String>): String =
    loginId?.let { id ->
        println("Map에서 이름 조회=$id")
        names[id] // id가 있어도 Map에 해당 키가 없으면 람다가 null을 반환한다.
    } ?: "이름 없음"

fun main() {
    println("null에 ?.let 적용한 결과=${safeLength(null)}")
    println("null에 let 적용한 결과=${plainLength(null)}")
    println("문자열 길이=${safeLength("원두")}")
    val names = mapOf("shop02" to "두 번째 회원")
    println("Map에 없는 아이디의 이름=${lookupName("shop01", names)}")
    println("로그인 아이디가 null=${lookupName(null, names)}")
}