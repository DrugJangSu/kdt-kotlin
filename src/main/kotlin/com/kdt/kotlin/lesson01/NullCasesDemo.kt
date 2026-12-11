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
}