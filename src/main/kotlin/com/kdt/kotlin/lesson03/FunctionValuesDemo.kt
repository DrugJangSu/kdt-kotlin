package com.kdt.kotlin.lesson03

import com.kdt.kotlin.lesson02.PostSummary

fun titleOnly(post: PostSummary): String = post.title

fun applyFormatter(post: PostSummary, formatter: (PostSummary) -> String): String {
    // 전달받은 함수를 실제로 실행하는 위치다.
    return formatter(post)
}

fun main() {
    val post = PostSummary(12L, "원두", "shop01")
    // 괄호로 호출했으므로 immediate에는 계산을 마친 문자열이 담긴다.
    val immediate: String = titleOnly(post)
    // 함수 이름 앞에 ::를 붙이면 나중에 호출할 함수를 값으로 담는다.
    val stored: (PostSummary) -> String = ::titleOnly

    println("지금 호출한 결과=$immediate")
    println("저장한 함수 호출=${stored(post)}")
    println("함수 참조 전달=${applyFormatter(post, stored)}")
    println("람다 전달=${applyFormatter(post) { item -> "작성자: ${item.loginId}" }}")

    // 문자열을 출력하는 함수는 String 대신 Unit을 반환한다.
    val write: (String) -> Unit = { text -> println("출력 함수: $text") }
    write(post.title)
}