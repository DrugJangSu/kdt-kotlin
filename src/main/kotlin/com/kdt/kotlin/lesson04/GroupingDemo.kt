package com.kdt.kotlin.lesson04

import com.kdt.kotlin.lesson02.PostSummary

fun main() {

    val posts = listOf(
        PostSummary(1L, "처음 제목", "shop01"),
        PostSummary(2L, "다른 글", "shop01"),
        PostSummary(1L, "바뀐 제목", "shop02"),
    )

    val byId: Map<Long, PostSummary> = posts.associateBy { it.id }
    println("입력 건수=${posts.size}, id 맵 건수=${byId.size}")
    println("id 1에 남은 제목=${byId[1L]?.title}")

    val byAuthor : Map<String, List<PostSummary>> = posts.groupBy {it.loginId}
    println(byAuthor)
    println("shop01 제목= ${byAuthor["shop01"]?.map {it.title}}")

    val sizes = byAuthor.mapValues {(_, values) -> values.size}
    println(sizes)
}