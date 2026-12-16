package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

fun safeLength(text: String?): Int? = // text가 null일 수 있고, 그래서 반환도 Int?(null 가능)
    // 안전한 호출 때문에 text가 null인 경우에는 람다를 실행하지 않는다.
    text?.let { value -> value.length } // null이 아닐 때만 let 블록을 실행하고, 블록의 마지막 값(길이)을 반환

fun plainLength(text: String?): Int = // 이 함수는 null이어도 항상 Int를 돌려준다
    // 일반 호출은 text가 null이어도 람다에 그 값을 전달한다.
    text.let { value -> // ?. 없이 let을 호출하면 null도 value로 넘어온다
        println("일반 let에 null 전달=${value == null}") // value가 null인지 출력해서 확인
        value?.length ?: 0 // value가 null이면 길이 대신 0을 사용 (블록의 마지막 식이 반환값)
    }

fun lookupName(loginId: String?, names: Map<String, String>): String = // 로그인 아이디로 이름을 찾는 함수 (Map: 키-값 쌍 모음)
    loginId?.let { id -> // loginId가 null이 아닐 때만 실행, 값은 id라는 이름으로 사용
        println("Map에서 이름 조회=$id") // 조회가 실제로 일어났음을 출력
        names[id] // id가 있어도 Map에 해당 키가 없으면 람다가 null을 반환한다.
    } ?: "이름 없음" // 위 결과가 null이면(아이디가 null이거나 Map에 없음) 기본 문구 사용

fun main() { // 프로그램 시작점
    println("null에 ?.let 적용한 결과=${safeLength(null)}") // let이 실행되지 않아 null 출력
    println("null에 let 적용한 결과=${plainLength(null)}") // let이 실행되어 0 출력
    println("문자열 길이=${safeLength("원두")}") // "원두"는 2글자이므로 2 출력
    val names = mapOf("shop02" to "두 번째 회원") // 키 "shop02"에 값 "두 번째 회원"을 연결한 읽기 전용 Map
    println("Map에 없는 아이디의 이름=${lookupName("shop01", names)}") // shop01은 Map에 없으므로 "이름 없음"
    println("로그인 아이디가 null=${lookupName(null, names)}") // null이면 let이 실행되지 않아(조회 출력 없음) "이름 없음"
}
