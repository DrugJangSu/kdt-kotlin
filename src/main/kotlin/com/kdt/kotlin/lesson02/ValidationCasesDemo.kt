package com.kdt.kotlin.lesson02 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    val twenty = "a".repeat(20) // "a"를 20번 반복한 문자열 (경계값: 허용되는 최대 길이)
    val twentyOne = "a".repeat(21) // 21글자 (허용 범위를 1 넘김)

    val accepted = DraftPost(twenty, "본문") // 정확히 20자라서 통과한다
    println("생성한 제목 길이= ${accepted.title.length}") // 20

    try { // 예외가 날 것을 예상하는 코드
        DraftPost(twentyOne, "본문") // 21자라서 init의 검사에서 예외 발생
    } catch (ex: IllegalArgumentException) { // 예외를 잡아서
        println("21자 제목 거절= ${ex.message}") // 거절 메시지 출력
    }

    val draft = DraftPost("원래 제목", "본문") // 정상 객체 생성
    try { // 변경 시도
        draft.rename("   ") // 공백뿐인 제목은 거절된다
    } catch (ex: IllegalArgumentException) { // 예외를 잡는다
        println("공백 제목 거절= ${ex.message}") // 거절 메시지 출력
    }

    println("거절 후 제목=${draft.title}") // 실패했으니 "원래 제목" 그대로

    draft.rename("새 제목") // 올바른 제목으로 변경
    println("정상 변경 후 제목=${draft.title}") // "새 제목"


}
