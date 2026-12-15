package com.kdt.kotlin.lesson03 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // lesson02의 PostSummary 사용

fun stopAtBlank(posts: List<PostSummary>) { // 제목이 빈 글을 만나면 전체 작업을 멈추는 함수
    posts.forEach { post -> // 글을 하나씩 꺼내 람다 안의 코드를 실행
        if (post.title.isBlank()) { // 제목이 비었거나 공백뿐이면
            return // stopAtBlank 함수를 끝낸다.
        }
        println("처리: ${post.title}") // 정상 제목은 처리(출력)
    }
    // 위에서 비지역 반환이 발생하면 이 줄에 도달하지 않는다.
    println("전체 순회 완료") // 끝까지 돌았을 때만 출력된다
}

fun skipBlank(posts: List<PostSummary>) { // 제목이 빈 글만 건너뛰고 계속 처리하는 함수
    posts.forEach { post -> // 글을 하나씩 처리
        if (post.title.isBlank()) { // 제목이 비어 있으면
            return@forEach // 현재 원소의 람다 호출만 끝낸다.
        }
        println("처리: ${post.title}") // 정상 제목 처리
    }
    println("전체 순회 완료") // 건너뛰기만 했으니 항상 도달한다
}

fun main() { // 프로그램 시작점
    val posts = listOf( // 읽기 전용 목록 생성
        PostSummary(1L, "첫 글", "shop01"), // 정상 글
        PostSummary(2L, "   ", "shop01"), // 제목이 공백뿐인 글
        PostSummary(3L, "마지막 글", "shop01"), // 정상 글
    )
    println("[함수 종료]") // 구분용 출력
    stopAtBlank(posts) // "첫 글"만 처리하고 함수가 끝난다
    println("[현재 원소만 건너뛰기]") // 구분용 출력
    skipBlank(posts) // 공백 글만 건너뛰고 "마지막 글"까지 처리한다
}
