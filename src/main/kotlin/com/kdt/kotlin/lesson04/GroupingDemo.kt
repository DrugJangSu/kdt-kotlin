package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun main() { // 프로그램 시작점

    val posts = listOf( // 글 3개가 든 읽기 전용 목록
        PostSummary(1L, "처음 제목", "shop01"), // shop01이 쓴 글 (id 1)
        PostSummary(2L, "다른 글", "shop01"), // shop01이 쓴 글 (id 2)
        PostSummary(1L, "바뀐 제목", "shop02"), // shop02가 쓴 글 (id가 첫 글과 같은 1)
    )

    val byId: Map<Long, PostSummary> = posts.associateBy { it.id } // associateBy: 기준값(id)을 key로 하는 Map을 만든다. key가 겹치면 나중 원소가 앞의 것을 덮어쓴다
    println("입력 건수=${posts.size}, id 맵 건수=${byId.size}") // 입력 3건, id 1이 겹쳐 하나로 합쳐지므로 맵은 2건
    println("id 1에 남은 제목=${byId[1L]?.title}") // byId[1L]: key로 값을 꺼낸다. ?.는 값이 null이 아닐 때만 title을 읽는다 -> 바뀐 제목 (나중 글이 남음)

    val byAuthor : Map<String, List<PostSummary>> = posts.groupBy {it.loginId} // groupBy: 기준값(loginId)이 같은 원소끼리 묶어 Map<기준값, 목록>을 만든다 (겹쳐도 버리지 않음)
    println(byAuthor) // 작성자별로 묶인 결과 출력 -> shop01은 글 2개, shop02는 글 1개
    println("shop01 제목= ${byAuthor["shop01"]?.map {it.title}}") // shop01의 글 목록에서 제목만 뽑아 출력 -> [처음 제목, 다른 글]

    val sizes = byAuthor.mapValues {(_, values) -> values.size} // mapValues: key는 그대로 두고 값만 바꾼다 (글 목록 -> 글 개수). _는 쓰지 않는 key를 뜻한다
    println(sizes) // 작성자별 글 개수 출력 -> {shop01=2, shop02=1}

    val directCounts: Map<String, Int> = posts.groupingBy {it.loginId}.eachCount(); // groupingBy + eachCount: 목록을 만들지 않고 기준값(loginId)별 개수만 바로 센다 -> {shop01=2, shop02=1}
}
