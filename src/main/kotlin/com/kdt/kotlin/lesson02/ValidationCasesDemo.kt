package com.kdt.kotlin.lesson02

fun main() {
    val twenty = "a".repeat(20)
    val twentyOne = "a".repeat(21)

    val accepted = DraftPost(twenty, "본문")
    println("생성한 제목 길이= ${accepted.title.length}")

    try {
        DraftPost(twentyOne, "본문")
    } catch (ex: IllegalArgumentException) {
        println("21자 제목 거절= ${ex.message}")
    }

    val draft = DraftPost("원래 제목", "본문")
    try {
        draft.rename("   ")
    } catch (ex: IllegalArgumentException) {
        println("공백 제목 거절= ${ex.message}")
    }

    println("거절 후 제목=${draft.title}")

    draft.rename("새 제목")
    println("정상 변경 후 제목=${draft.title}")


}