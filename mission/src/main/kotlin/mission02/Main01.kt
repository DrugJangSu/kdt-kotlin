package mission02

object PostRules {
    const val MAX_TITLE = 20
}

class Post(title: String, val body: String) {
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

fun safeUpdateTitle(post: Post, input: Any?): String {
    if (input == null) {
        return "제목이 없습니다."
    }
    if (input !is String) {
        return "문자열이 아닙니다."
    }

    return try {
        post.rename(input)
        "변경 완료: ${post.title}"
    } catch (ex: IllegalArgumentException) {
        "검증 실패: ${ex.message}"
    }
}

fun main() {
    val post = Post("원두 소개", "처음 작성한 본문입니다.")
    println("초기 제목: ${post.title}")

    val inputs = listOf<Any?>(
        "오늘의 커피",
        null,
        42,
        "   ",
        "이 제목은 스무 자를 확실히 넘기는 아주 긴 제목입니다",
        "커피"
    )

    for (input in inputs) {
        println(safeUpdateTitle(post, input))
        println("현재 제목: ${post.title}")
    }
}