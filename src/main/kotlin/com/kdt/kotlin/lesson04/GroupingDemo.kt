package com.kdt.kotlin.lesson04

import com.kdt.kotlin.lesson02.PostSummary

fun main() {

    val posts = listOf(
        PostSummary(1L, "처음 제목", "shop01"),
        PostSummary(2L, "다른 글", "=shop01"),
        PostSummary(3L, "바뀐 제목", "shop02"),
    )
}