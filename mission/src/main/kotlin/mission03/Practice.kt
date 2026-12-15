package mission03 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // 메인 프로젝트의 PostSummary 사용
import com.kdt.kotlin.lesson02.Titled // 메인 프로젝트의 Titled 사용

// 1) titleOf랑 거의 같음
fun <T : Titled> headingOf(item: T): String = "제목: ${item.title}" // Titled를 구현한 타입만 받아 "제목: ..." 문자열을 만든다

// 2) line이랑 거의 같음
fun PostSummary.simpleLine(prefix: String = "게시글"): String = "$prefix: #$id $title ($loginId)" // PostSummary에 붙인 확장 함수. prefix 기본값 "게시글"

// 3) 힌트 그대로
fun collect(vararg posts: PostSummary): List<PostSummary> = listOf(*posts) // 가변 인자로 받은 글들을 *로 펼쳐 목록으로 만든다

// 4) skipBlank + render + 개수 세기
fun renderAll(
    posts: List<PostSummary>, // 처리할 글 목록
    formatter: (PostSummary) -> String, // 글을 문자열로 바꾸는 방법(함수)
    write: (String) -> Unit, // 문자열을 어디에 쓸지(출력 방법)를 정하는 함수
): Int { // 처리한 글의 개수를 돌려준다
    var count = 0 // 처리 개수 카운터
    posts.forEach { post -> // 글을 하나씩 확인
        if (post.title.isBlank()) { // 제목이 공백이면
            return@forEach // 이번 글만 건너뛰고 다음 글로
        }
        write(formatter(post)) // 문자열로 만들고 출력 함수로 넘긴다
        count++ // 처리 개수 1 증가
    }
    return count // 총 처리 개수 반환
}

fun main() { // 프로그램 시작점
    val first = PostSummary(1L, "원두", "shop01") // 정상 글
    val blank = PostSummary(2L, "   ", "shop01") // 제목이 공백인 글
    val last = PostSummary(3L, "드립", "shop02") // 정상 글

    println(headingOf(first)) // "제목: 원두"
    println(first.simpleLine()) // 기본 prefix 사용
    println(first.simpleLine(prefix = "추천")) // prefix를 바꿔 호출

    val direct = collect(first, blank, last) // 글 3개를 직접 나열해 전달
    direct.forEach { println("직접 전달: [${it.title}]") } // it은 람다의 단일 인자 기본 이름

    val array = arrayOf(first, blank, last) // 이미 배열로 가진 경우
    val spread = collect(*array) // *로 배열을 펼쳐서 전달
    spread.forEach { println("배열 펼침: [${it.title}]") } // 결과 확인

    val count1 = renderAll(collect(first, blank, last), { headingOf(it) }) { println(it) } // 마지막 인자(write)는 괄호 밖 람다로 쓸 수 있다
    println("처리 건수=$count1") // 공백 글을 뺀 2건

    val count2 = renderAll(spread, { it.simpleLine(prefix = "추천") }, ::println) // println 함수 자체를 write로 전달
    println("처리 건수=$count2") // 마찬가지로 2건
}
