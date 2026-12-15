package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun main() { // 프로그램 시작점
    val posts = listOf( // 글 3개가 든 읽기 전용 목록
        PostSummary(3L, "beta", "shop02"), // shop02가 쓴 글
        PostSummary(2L, "alpha", "shop01"), // shop01이 쓴 글
        PostSummary(1L, "alpha", "shop01") // shop01이 쓴 글
    )
    val mine: List<PostSummary> = posts.filter {it.loginId == "shop01"} // filter: 조건이 참인 원소만 골라 새 목록을 만든다 (shop01의 글 2개). it은 원소 하나를 가리키는 기본 이름

    val titles: List<String> = mine.map {it.title} // map: 각 원소를 다른 값으로 바꿔 새 목록을 만든다 (글 -> 제목) -> [alpha, alpha]
    println("선택한 id=${mine.map {it.id}}") // 글에서 id만 뽑아 출력 -> [2, 1]
    println("제목 목록=$titles") // 제목 목록 출력
    titles.forEach { title -> println("제목 출력=$title")} // forEach: 원소마다 한 번씩 코드를 실행한다. 여기서는 title이라는 이름을 직접 붙였다
    println("원본 건수=${posts.size}") // filter/map은 원본을 바꾸지 않으므로 여전히 3

    val converted: List<Long> = listOf("1", "x", "2").mapNotNull {it.toLongOrNull()} // mapNotNull: 변환 결과가 null(숫자가 아닌 "x")인 원소는 버리고 모은다 -> [1, 2]
}
