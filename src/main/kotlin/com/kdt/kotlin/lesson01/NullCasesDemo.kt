package com.kdt.kotlin.lesson01 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    val missing: String? = null // 값이 없는(null) 문자열
    val empty = "" // 글자가 하나도 없는 빈 문자열 (null과는 다르다)
    val spaces = "  " // 공백 두 칸만 있는 문자열

    println("null의 안전한 길이=${missing?.length}") // null이라 길이를 못 구하고 null이 출력된다
    println("null의 기본 길이=${missing?.length ?: 0}") // null이면 대신 0을 쓴다
    println("빈 문자열 길이=${empty.length}") // 0
    println("공백 문자열 길이=${spaces.length}") // 2 (공백도 글자로 센다)

    println("빈 문자열 isEmpty=${empty.isEmpty()}") // 글자가 0개인가? -> true
    println("공백 문자열 isEmpty=${spaces.isEmpty()}") // 공백 2개가 있으므로 false
    println("공백 문자열 isBlank=${spaces.isBlank()}") // 공백뿐이면 true (isEmpty와의 차이점)
    println("null isNullOrBlank=${missing.isNullOrBlank()}") // null이어도 안전하게 검사 가능 -> true

//    val message = if(page==0) "첫페이지" else "다음 페이지"   (if도 값을 돌려주는 식으로 쓸 수 있다)

}

fun statusText(status:Int):String = when(status) { // 숫자를 받아 문자열을 돌려주는 함수. when은 다른 언어의 switch와 비슷하다
    200 -> "조회 성공" // status가 200이면 이 문자열을 반환
    201 -> "저장 성공" // 201이면 이 문자열을 반환
    404 -> "게시글 없음" // 404이면 이 문자열을 반환
    else -> "기타응답" // 위 어디에도 해당하지 않을 때
}

fun nicknameLength(nickname:String?):Int{ // null일 수도 있는 닉네임을 받아 길이를 돌려주는 함수
    return nickname?.length ?: 0 // null이면 0, 아니면 실제 길이
}

fun titleLength(value: Any?) : Int{ // 어떤 타입이든(null 포함) 받을 수 있는 함수
    if (value !is String) { // value가 문자열이 아니라면
        return 0 // 길이를 0으로 돌려주고 끝낸다
    }
    return value.length // 여기까지 왔다면 String이 확실해서 .length를 바로 쓸 수 있다(스마트 캐스트)
}

//fun titleOrFallback(value:Any?): String = (value as? String) ?: "제목 없음"
//fun titleOrFallback(value:Any?): String = (42 as? String) ?: throw IllegalArgumentException("good")
fun titleOrFallback(value:Any?): String = (42 as? String) ?: 42.toString()
// 위 줄: as? 는 "String으로 바꿔보고 안 되면 null". 42는 문자열이 아니라 null이 되고, ?: 뒤의 "42" 문자열이 쓰인다

// Any는 Java의 Object와 비슷하다 (단, Any는 null 불가 → null까지 받으려면 Any?)
// Unit은 Java의 void와 비슷하다 (반환 타입에서 생략 가능)

// Nothing: 이 함수는 절대 정상적으로 끝나지 않는다는 뜻.
// 무조건 예외를 던지기 때문에 돌아오는 일이 없다. (예외 처리가 아니라 예외 발생 역할)
fun stopWithMessage(message:String) : Nothing {
    throw IllegalStateException(message) // 예외(오류)를 일부러 발생시켜 프로그램 흐름을 중단한다
}
