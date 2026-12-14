package com.kdt.kotlin.lesson02

class SimplePost(val title: String, var body: String)

object PostRules {
    const val MAX_TITLE = 20
}

interface Titled {
    val title: String
}


class DraftPost(title: String, val body: String) : Titled {
    override var title: String = title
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
        require(value.length <= PostRules.MAX_TITLE) { "제목은 20자 이내로 입력해주세요." }
    }

}

data class PostSummary(val id: Long, override val title: String, val loginId: String) : Titled {
    val preview: String
        get() = title.take(8)

    companion object {
        fun from(draft: DraftPost, id: Long, loginId: String): PostSummary = PostSummary(id, draft.title, loginId)
    }

}

enum class SaveState(val label: String) {
    NEW("작성 중"),
    SAVED("저장 완료")
}

fun stateMessage(state: SaveState): String = when (state) {
    SaveState.NEW -> "아직 저장하지 않았습니다."
    SaveState.SAVED -> "저장했습니다."
}


fun main() {
    val draft = DraftPost("커피 원두 소개", "오늘 입고한 원두입니다.")
    draft.rename("오늘의 원두")
    val first = PostSummary.from(draft, 1L, "shop01")
    val same = PostSummary(1L, "오늘의 원두", "shop01")
    // 원본의 id와 작성자는 복사하고 새 요약의 제목만 바꾼다.
    val edited = first.copy(title = "내일의 원두")
    println("같은 값: ${first == same}")
    println("같은 객체: ${first === same}")
    println("원본: ${first.title}, 복사본: ${edited.title}")
    // 주 생성자에 선언한 프로퍼티 순서로 세 값을 꺼낸다.
    val (id, title, loginId) = first
    println("$id / $title / $loginId")

    println("미리보기: ${first.preview}")
    println("상태: ${SaveState.SAVED.label}")
    println(stateMessage(SaveState.SAVED))

    try {
        draft.rename("   ")
    } catch (e: IllegalArgumentException) {
        println("변경 거절: ${e.message}")
    }
    println("거절 후 제목: ${draft.title}")

}