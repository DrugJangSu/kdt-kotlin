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
    println("변환에 성공한 숫자=$converted") // 변환에 성공한 숫자 목록 출력 -> [1, 2]
    println("없는 글=${posts.firstOrNull{ it.id == 99L }}") // firstOrNull { 조건 }: 조건에 맞는 첫 원소를 돌려주고, 하나도 없으면 오류 대신 null (이름 끝 OrNull = 없으면 null) -> null
    println("shop01 글 있음=${posts.any {it.loginId == "shop01"}}") // any: 조건에 맞는 원소가 하나라도 있으면 true, 하나도 없으면 false -> true
    println("모두 shop01=${posts.all{it.loginId == "shop01"}}") // all: 모든 원소가 조건에 맞아야 true, 하나라도 어긋나면 false -> false (shop02 글이 있음)

    val empty = emptyList<PostSummary>() // emptyList: 원소가 하나도 없는 빈 목록을 만든다 (<PostSummary>는 담을 원소의 종류)
    println("빈 목록 any=${empty.any {it.loginId == "shop01"}}") // 빈 목록에는 조건에 맞는 원소가 없으므로 false
    println("빈 목록 all=${empty.all {it.loginId == "shop01"}}") // 어긋나는 원소도 없으므로 true (비어 있으면 all은 항상 true)

    val ordered = posts.sortedWith( // sortedWith: 비교 규칙(comparator)대로 정렬한 새 목록을 만든다 (원본은 그대로)
        comparator = compareBy<PostSummary> {it.title} // compareBy: 비교 기준을 정한다 (여기서는 title 알파벳순) -> alpha, alpha, beta
    )
}
