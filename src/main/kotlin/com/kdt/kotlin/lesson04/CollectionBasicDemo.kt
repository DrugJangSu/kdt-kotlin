package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    val titles: List<String> = listOf("alpha", "beta", "alpha") // List: 순서가 있고 중복을 허용하는 목록(읽기 전용)
    println("목록 건수=${titles.size}") // 원소 개수 -> 3
    println("첫 원소=${titles[0]}") // 인덱스는 0부터 시작 -> "alpha"

    println("없는 인덱스=${titles.getOrNull(99)}") // 범위를 벗어나도 오류 대신 null을 돌려준다

    val authors: Set<String> = setOf("shop01", "shop01", "shop02") // Set: 중복을 자동으로 제거하는 집합
    println("중복 제거 후 건수: ${authors.size}") // 2
    println("shop01 포함=${authors.contains("shop01")}") // 안에 들어 있는지 확인 -> true

    val byId: Map<Long, String> = mapOf(1L to "alpha", 2L to "beta") // Map: "키 to 값" 쌍으로 저장. id로 제목을 찾는 사전 같은 구조
    println("1번 제목=${byId[1L]}") // 키로 값 조회 -> "alpha"
    println("없는 키=${byId[99L]}") // 없는 키는 null

    println("목록 값 비교=${listOf("alpha", "beta") == listOf("alpha", "beta")}") // ==는 내용 비교. 순서와 값이 같아서 true
    println("목록 순서 비교=${listOf("alpha", "beta") == listOf("beta", "alpha")}") // 값은 같아도 순서가 달라서 false

    val editable = mutableListOf("alpha") // mutableListOf: 원소를 추가/삭제할 수 있는 수정 가능한 목록 (listOf는 읽기 전용)
    editable.add("beta") // 맨 뒤에 "beta" 추가 -> [alpha, beta]
    editable.remove("alpha") // 값이 "alpha"인 원소를 삭제 -> [beta]
    println("변경한 목록=$editable") // 목록 전체를 출력 -> [beta]
}
