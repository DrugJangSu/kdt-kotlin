package com.kdt.kotlin.lesson04

fun main() {
    val titles: List<String> = listOf("alpha", "beta", "alpha")
    println("목록 건수=${titles.size}")
    println("첫 원소=${titles[0]}")

    println("없는 인덱스=${titles.getOrNull(99)}")

    val authors: Set<String> = setOf("shop01", "shop01", "shop02")
    println("중복 제거 후 건수: ${authors.size}")
    println("shop01 포함=${authors.contains("shop01")}")

    val byId: Map<Long, String> = mapOf(1L to "alpha", 2L to "beta")
    println("1번 제목=${byId[1L]}")
    println("없는 키=${byId[99L]}")

    println("목록 값 비교=${listOf("alpha", "beta") == listOf("alpha", "beta")}")
    println("목록 순서 비교=${listOf("alpha", "beta") == listOf("beta", "alpha")}")
}