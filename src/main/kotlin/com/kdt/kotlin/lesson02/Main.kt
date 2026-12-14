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
        require(value.length <= PostRules.MAX_TITLE) { "제목은 20자 이내로 입력해 주세요." }
    }
}

data class PostSummary(
    val id: Long,
    override val title: String,
    val loginId: String,
) : Titled {
    val preview: String
        get() = title.take(8)

    companion object {
        fun from(draft: DraftPost, id: Long, loginId: String): PostSummary =
            PostSummary(id, draft.title, loginId)
    }
}

enum class SaveState (val label: String) {
    NEW("작성 중"),
    SAVED("저장 완료")
}

fun stateMessage(state: SaveState) : String = when(state) {
    SaveState.NEW -> "아직 저장하지 않았습니다."
    SaveState.SAVED -> "저장했습니다."
}

fun main() {
    val draft = DraftPost("오늘의 원두", "본문")
    val summary = PostSummary.from(draft, 1L, "shop01")
    val draftTitle: Titled = draft
    val summaryTitle: Titled = summary

    println("초안에서 읽기=${draftTitle.title}")
    println("요약에서 읽기=${summaryTitle.title}")
    draft.rename("새 제목")
    println("변경한 초안=${draftTitle.title}")
    println("기존 요약=${summaryTitle.title}")
}