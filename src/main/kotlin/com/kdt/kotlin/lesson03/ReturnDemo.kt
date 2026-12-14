package com.kdt.kotlin.lesson03

import com.kdt.kotlin.lesson02.PostSummary

fun stopAtBlank(posts: List<PostSummary>) {
    posts.forEach { post ->
        if (post.title.isBlank()) {
            return // stopAtBlank 함수를 끝낸다.
        }
        println("처리: ${post.title}")
    }
    // 위에서 비지역 반환이 발생하면 이 줄에 도달하지 않는다.
    println("전체 순회 완료")
}

fun skipBlank(posts: List<PostSummary>) {
    posts.forEach { post ->
        if (post.title.isBlank()) {
            return@forEach // 현재 원소의 람다 호출만 끝낸다.
        }
        println("처리: ${post.title}")
    }
    println("전체 순회 완료")
}

fun main() {
    val posts = listOf(
        PostSummary(1L, "첫 글", "shop01"),
        PostSummary(2L, "   ", "shop01"),
        PostSummary(3L, "마지막 글", "shop01"),
    )
    println("[함수 종료]")
    stopAtBlank(posts)
    println("[현재 원소만 건너뛰기]")
    skipBlank(posts)
}