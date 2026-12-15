package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun sortedAuthorPosts(posts: List<PostSummary>, loginId:String): List<PostSummary> = posts.filter {it.loginId == loginId}.sortedWith(compareBy<PostSummary> {it.title}.thenBy {it.id}) // 해당 작성자의 글만 골라(filter) 제목순으로 정렬하고, 제목이 같으면 thenBy로 id순 정렬한다

fun countByAuthor(posts:List<PostSummary>): Map<String,Int> = // 작성자(loginId)별 글 개수를 Map으로 돌려주는 함수
    posts.groupingBy {it.loginId}.eachCount() // groupingBy + eachCount: loginId가 같은 글끼리 묶어 개수만 센다 -> {shop02=1, shop01=2}

fun main() { // 프로그램 시작점
    val posts = listOf( // 글 3개가 든 읽기 전용 목록
        PostSummary(3L, "beta", "shop02"), // shop02가 쓴 글
        PostSummary(2L, "alpha", "shop01"), // shop01이 쓴 글 (제목이 아래 글과 같다)
        PostSummary(1L, "alpha", "shop01"), // shop01이 쓴 글 (제목이 같으면 id가 작은 이 글이 먼저 온다)
    )

}
