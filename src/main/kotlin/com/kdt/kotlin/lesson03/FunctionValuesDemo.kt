package com.kdt.kotlin.lesson03 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun titleOnly(post: PostSummary): String = post.title // 글에서 제목만 꺼내 돌려주는 함수

fun applyFormatter(post: PostSummary, formatter: (PostSummary) -> String): String { // 함수를 인자로 받는 함수. (PostSummary) -> String 은 "글을 받아 문자열을 주는 함수" 타입
    // 전달받은 함수를 실제로 실행하는 위치다.
    return formatter(post) // 받은 함수를 호출하고 그 결과를 돌려준다
}

fun main() { // 프로그램 시작점
    val post = PostSummary(12L, "원두", "shop01") // 테스트용 글 생성
    // 괄호로 호출했으므로 immediate에는 계산을 마친 문자열이 담긴다.
    val immediate: String = titleOnly(post) // 지금 바로 실행해서 결과(문자열)를 저장
    // 함수 이름 앞에 ::를 붙이면 나중에 호출할 함수를 값으로 담는다.
    val stored: (PostSummary) -> String = ::titleOnly // 실행하지 않고 함수 자체를 변수에 저장(함수 참조)

    println("지금 호출한 결과=$immediate") // "원두"
    println("저장한 함수 호출=${stored(post)}") // 변수에 담은 함수를 나중에 호출 -> "원두"
    println("함수 참조 전달=${applyFormatter(post, stored)}") // 저장한 함수를 다른 함수의 인자로 전달
    println("람다 전달=${applyFormatter(post) { item -> "작성자: ${item.loginId}" }}") // 람다: 이름 없는 함수를 즉석에서 만든다. 마지막 인자가 함수면 괄호 밖으로 뺄 수 있다

    // 문자열을 출력하는 함수는 String 대신 Unit을 반환한다.
    val write: (String) -> Unit = { text -> println("출력 함수: $text") } // 문자열을 받아 출력만 하는 람다(반환값 없음 = Unit)
    write(post.title) // 저장한 람다 호출
}
