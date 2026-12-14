package com.kdt.kotlin.lesson02

class SimplePost(val title: String, var body: String)

object PostRules {
    const val MAX_TITLE = 20
}

class DraftPost(title: String, val body: String) {
    var title: String = title
        private set(value) {
            validateTitle(value)
            field = value
        }

    init {
        validateTitle(this.title)
    }

    fun rename(newTitle: String) {
        title = newTitle
    }

    private fun validateTitle(value: String) {
        require(value.isNotBlank()) { "제목을 입력해 주세요." }
        require(value.length <= PostRules.MAX_TITLE) { "제목은 20자 이내로 입력해 주세요." }
    }
}

fun main() {
    val draft = DraftPost("커피 원두 소개", "오늘 입고한 원두입니다.")
    draft.rename("오늘의 원두")
    println("정상 변경=${draft.title}")

    try {
        draft.rename("   ")
    } catch (ex: IllegalArgumentException) {
        println("변경 거절=${ex.message}")
    }
    println("거절 후 제목=${draft.title}")
}