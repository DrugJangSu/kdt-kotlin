package lesson03

import com.kdt.kotlin.lesson02.PostSummary
import com.kdt.kotlin.lesson02.Titled

// 1) titleOf랑 거의 같음
fun <T : Titled> headingOf(item: T): String = "제목: ${item.title}"

// 2) line이랑 거의 같음
fun PostSummary.simpleLine(prefix: String = "게시글"): String = "$prefix: #$id $title ($loginId)"

// 3) 힌트 그대로
fun collect(vararg posts: PostSummary): List<PostSummary> = listOf(*posts)

// 4) skipBlank + render + 개수 세기
fun renderAll(
    posts: List<PostSummary>,
    formatter: (PostSummary) -> String,
    write: (String) -> Unit,
): Int {
    var count = 0
    posts.forEach { post ->
        if (post.title.isBlank()) {
            return@forEach
        }
        write(formatter(post))
        count++
    }
    return count
}

fun main() {
    val first = PostSummary(1L, "원두", "shop01")
    val blank = PostSummary(2L, "   ", "shop01")
    val last = PostSummary(3L, "드립", "shop02")

    println(headingOf(first))
    println(first.simpleLine())
    println(first.simpleLine(prefix = "추천"))

    val direct = collect(first, blank, last)
    direct.forEach { println("직접 전달: [${it.title}]") }

    val array = arrayOf(first, blank, last)
    val spread = collect(*array)
    spread.forEach { println("배열 펼침: [${it.title}]") }

    val count1 = renderAll(collect(first, blank, last), { headingOf(it) }) { println(it) }
    println("처리 건수=$count1")

    val count2 = renderAll(spread, { it.simpleLine(prefix = "추천") }, ::println)
    println("처리 건수=$count2")
}