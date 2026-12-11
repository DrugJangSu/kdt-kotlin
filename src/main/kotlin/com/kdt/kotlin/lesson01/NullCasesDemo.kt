package com.kdt.kotlin.lesson01

fun main() {
    val missing: String? = null
    val empty = ""
    val spaces = "  "

    println("null의 안전한 길이=${missing?.length}")
    println("null의 기본 길이=${missing?.length ?: 0}")
    println("빈 문자열 길이=${empty.length}")
    println("공백 문자열 길이=${spaces.length}")

    println("빈 문자열 isEmpty=${empty.isEmpty()}")
    println("공백 문자열 isEmpty=${spaces.isEmpty()}")
    println("공백 문자열 isBlank=${spaces.isBlank()}")
    println("null isNullOrBlank=${missing.isNullOrBlank()}")

//    val message = if(page==0) "첫페이지" else "다음 페이지"

}

fun statusText(status:Int):String = when(status) {
    200 -> "조회 성공"
    201 -> "저장 성공"
    404 -> "게시글 없음"
    else -> "기타응답"
}

fun nicknameLength(nickname:String?):Int{
    return nickname?.length ?: 0
}

fun titleLength(value: Any?) : Int{
    if (value !is String) {
        return 0
    }
    return value.length
}

//fun titleOrFallback(value:Any?): String = (value as? String) ?: "제목 없음"
//fun titleOrFallback(value:Any?): String = (42 as? String) ?: throw IllegalArgumentException("good")
fun titleOrFallback(value:Any?): String = (42 as? String) ?: 42.toString()

// Any는 Java의 Object와 비슷하다 (단, Any는 null 불가 → null까지 받으려면 Any?)
// Unit은 Java의 void와 비슷하다 (반환 타입에서 생략 가능)

// Nothing: 이 함수는 절대 정상적으로 끝나지 않는다는 뜻.
// 무조건 예외를 던지기 때문에 돌아오는 일이 없다. (예외 처리가 아니라 예외 발생 역할)
fun stopWithMessage(message:String) : Nothing {
    throw IllegalStateException(message)
}
