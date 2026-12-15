package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun main() { // 프로그램 시작점

    val posts = listOf( // 글 3개가 든 읽기 전용 목록
        PostSummary(1L, "alpha", "shop01"), // shop01이 쓴 글 (제목 5글자)
        PostSummary(2L, "beta", "shop02"), // shop02가 쓴 글 (제목 4글자)
        PostSummary(3L, "gamma", "shop01") // shop01이 쓴 글 (제목 5글자)
    )

    println("shop01 건수=${posts.count {it.loginId == "shop01"}}") // count: 조건에 맞는 원소의 개수를 센다 -> 2
    println("제목 길이 합계=${posts.sumOf {it.title.length}}") // sumOf: 각 원소에서 뽑은 숫자(제목 길이)를 모두 더한다 -> 5 + 4 + 5 = 14
    println("한줄 제목=${posts.joinToString (" / ") {it.title}}") // joinToString: 원소를 구분자(" / ")로 이어 붙여 문자열 하나로 만든다 -> alpha / beta / gamma

    val groups = listOf(listOf("alpha", "beta"), listOf("gamma")) // 목록 안에 목록이 든 구조 (문자열 2개짜리 목록 + 1개짜리 목록)
    println("그룹별 건수=${groups.map {it.size}}") // map: 각 그룹을 그 크기로 바꾼다 -> [2, 1]
    println("펼친 목록=${groups.flatMap { group -> group }}") // flatMap: 각 원소를 목록으로 바꾼 뒤 한 줄로 이어 붙인다 -> [alpha, beta, gamma]
    println("flatten 결과=${groups.flatten()}") // flatten: 목록 안의 목록을 변환 없이 그대로 한 줄로 펼친다 -> [alpha, beta, gamma]
}
