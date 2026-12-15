package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

class MissingPostException(id: Long) : RuntimeException("게시글이 없습니다. id=$id") // 글을 못 찾았을 때 던지는 우리만의 예외. RuntimeException을 상속하고 메시지에 id를 담는다

// 일치하는 글이 없을 수 있는 검색의 반환 타입이다.
fun findPostOrNull(posts: List<PostSummary>, id: Long): PostSummary? = // PostSummary?: 끝의 ?는 결과가 null일 수도 있다는 뜻 (못 찾으면 null)
    posts.firstOrNull { it.id == id } // 조건(id가 같은 글)에 맞는 첫 글을 돌려주고, 없으면 null

// 글이 있어야 다음 처리를 할 수 있으므로 조회 실패를 예외로 알린다.
fun requirePost(posts: List<PostSummary>, id: Long): PostSummary = // 반환 타입에 ?가 없다 -> 반드시 글을 돌려주거나, 못 찾으면 예외로 끝난다
    findPostOrNull(posts, id) ?: throw MissingPostException(id) // ?: (엘비스 연산자): 왼쪽이 null이면 오른쪽을 실행한다. 여기서는 null일 때 예외를 던진다

fun main() { // 프로그램 시작점
    val posts = listOf(PostSummary(1L, "원두", "shop01")) // 글 1개(id 1)만 든 읽기 전용 목록
    // 화면 문구만 만들 때는 검색 실패를 안내 문자열로 바꿀 수 있다.
    val optional = findPostOrNull(posts, 99L) // id 99인 글은 없으므로 null이 담긴다
    println("표시용 기본값=${optional?.title ?: "검색 결과 없음"}") // ?.는 null이 아닐 때만 title을 읽고, null이면 ?:의 오른쪽 문구를 쓴다 -> 검색 결과 없음
    println("필수 조회 성공=${requirePost(posts, 1L).title}") // id 1인 글이 있으므로 예외 없이 제목을 읽는다 -> 원두
    try { // try: 예외가 날 수 있는 코드를 감싼다
        requirePost(posts, 99L) // id 99인 글이 없으므로 MissingPostException이 던져진다
    } catch (ex: MissingPostException) { // catch: 해당 예외가 발생했을 때 프로그램이 멈추지 않고 여기서 처리한다
        println("필수 조회 실패=${ex.message}") // 예외에 담긴 메시지를 출력한다 -> 게시글이 없습니다. id=99
    }
}
