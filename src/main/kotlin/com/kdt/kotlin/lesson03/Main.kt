package com.kdt.kotlin.lesson03

import com.kdt.kotlin.lesson02.PostSummary
import com.kdt.kotlin.lesson02.Titled

fun titleText(post: PostSummary): String = "제목: ${post.title}"

fun render(post: PostSummary, formatter: (PostSummary) -> String): String =
    // 문자열을 만드는 방식은 호출마다 받은 formatter가 정한다.
    formatter(post)

fun PostSummary.line(prefix: String = "게시글"): String =
    "$prefix #$id: $title ($loginId)"

data class ValueBox<T>(val value: T)

fun <T> twice(value: T): List<T> = listOf(value, value)

fun <T : Titled> titleOf(item: T): String = item.title

fun main() {
    val post = PostSummary(id = 7L, title = "드립 커피", loginId = "shop01")
    // 람다의 마지막 문자열이 formatter의 반환값이다.
    val titleFormatter: (PostSummary) -> String = { item -> "제목: ${item.title}" }

    println(render(post, titleFormatter))
    println(render(post, ::titleText))
    // 같은 입력에 다른 함수를 넘기면 이번에는 작성자 아이디가 반환된다.
    println(render(post) { it.loginId })
    println(post.line())
    println(post.line(prefix = "추천"))

    // 문자열 두 개를 만든 뒤 각 원소에 println을 한 번씩 호출한다.
    twice("확인").forEach(::println)

    val box: ValueBox<PostSummary> = ValueBox(post)
    println("보관한 제목: ${box.value.title}")
    println("타입 제한으로 읽은 제목: ${titleOf(post)}")
}