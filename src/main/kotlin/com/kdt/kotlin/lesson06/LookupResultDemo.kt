package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02에서 만든 게시글 요약 클래스를 가져온다

sealed interface LookupResult { // sealed: 가능한 구현체를 이 파일 안으로 제한한 인터페이스 (결과 종류가 정해져 있다)
    data class Found(val post: PostSummary) : LookupResult // 찾은 경우: 게시글 데이터를 함께 담는다
    // 조회할 게시글이 없을 때는 함께 넘길 데이터가 없다.
    data object Missing : LookupResult // 못 찾은 경우: 객체가 하나뿐이라 data object로 만든다
}

fun findResult(posts: List<PostSummary>, id: Long): LookupResult { // id로 게시글을 찾아 결과 타입으로 돌려주는 함수
    val post = posts.firstOrNull { it.id == id } ?: return LookupResult.Missing // 조건에 맞는 첫 글, 없으면 null이므로 Missing을 바로 반환
    return LookupResult.Found(post) // 찾았으면 게시글을 Found에 담아 반환
}

fun describe(result: LookupResult): String = when (result) { // 결과 종류에 따라 문구를 고르는 함수
    // Found 타입인 분기에서만 post 프로퍼티를 읽을 수 있다.
    is LookupResult.Found -> "조회 성공: ${result.post.title}" // is로 타입을 확인하면 result를 Found로 자동 인식 (스마트 캐스트)
    LookupResult.Missing -> "조회 결과 없음" // sealed라서 모든 경우를 적으면 else가 필요 없다
}

fun main() { // 프로그램 시작점
    val posts = listOf(PostSummary(1L, "원두", "shop01")) // 게시글이 하나 든 목록 만들기
    println(describe(findResult(posts, 1L))) // id 1은 있으므로 -> 조회 성공: 원두
    println(describe(findResult(posts, 99L))) // id 99는 없으므로 -> 조회 결과 없음
}
