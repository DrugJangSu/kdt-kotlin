package com.kdt.kotlin.lesson03 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 클래스 사용
import com.kdt.kotlin.lesson02.Titled // lesson02의 인터페이스 사용

fun titleText(post: PostSummary): String = "제목: ${post.title}" // 글을 "제목: ..." 형태 문자열로 바꾸는 함수

fun render(post: PostSummary, formatter: (PostSummary) -> String): String = // 글과 "문자열 만드는 방법(함수)"을 받는 함수
    // 문자열을 만드는 방식은 호출마다 받은 formatter가 정한다.
    formatter(post) // 받은 방법대로 문자열을 만들어 돌려준다

fun PostSummary.line(prefix: String = "게시글"): String = // PostSummary에 붙이는 확장 함수. prefix는 기본값이 "게시글"이라 생략 가능
    "$prefix #$id: $title ($loginId)" // 확장 함수 안에서는 id, title 같은 속성을 바로 쓸 수 있다

data class ValueBox<T>(val value: T) // 제네릭 클래스: T 자리에 어떤 타입이든 넣어 담을 수 있는 상자

fun <T> twice(value: T): List<T> = listOf(value, value) // 어떤 타입이든 받아 같은 값 두 개짜리 목록을 만드는 제네릭 함수

fun <T : Titled> titleOf(item: T): String = item.title // T를 Titled를 구현한 타입으로 제한(상한). 그래서 title을 꺼낼 수 있다

fun main() { // 프로그램 시작점
    val post = PostSummary(id = 7L, title = "드립 커피", loginId = "shop01") // 이름 붙인 인자로 생성하면 순서와 의미가 분명하다
    // 람다의 마지막 문자열이 formatter의 반환값이다.
    val titleFormatter: (PostSummary) -> String = { item -> "제목: ${item.title}" } // 람다를 변수에 저장. 마지막 식의 값이 반환값이 된다

    println(render(post, titleFormatter)) // 변수에 담은 람다 전달
    println(render(post, ::titleText)) // 일반 함수를 ::로 참조해 전달
    // 같은 입력에 다른 함수를 넘기면 이번에는 작성자 아이디가 반환된다.
    println(render(post) { it.loginId }) // 인자가 하나인 람다는 이름 없이 it으로 부를 수 있다
    println(post.line()) // prefix 기본값 "게시글" 사용
    println(post.line(prefix = "추천")) // prefix를 "추천"으로 바꿔 호출

    // 문자열 두 개를 만든 뒤 각 원소에 println을 한 번씩 호출한다.
    twice("확인").forEach(::println) // "확인"이 두 번 출력된다

    val box: ValueBox<PostSummary> = ValueBox(post) // PostSummary를 담은 상자
    println("보관한 제목: ${box.value.title}") // 상자에서 꺼내도 타입이 PostSummary라 title 사용 가능
    println("타입 제한으로 읽은 제목: ${titleOf(post)}") // Titled를 구현한 post라서 호출 가능
}
