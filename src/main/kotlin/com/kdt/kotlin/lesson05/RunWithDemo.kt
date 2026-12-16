package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.DraftPost // lesson02의 DraftPost 클래스 사용

fun main() { // 프로그램 시작점
    val draft = DraftPost("원두", "본문") // 제목 "원두", 본문 "본문"인 임시 글 객체 생성
    val totalLength: Int = draft.run { // run: 객체를 this로 사용하는 블록을 실행하고 마지막 식을 반환
        // run의 마지막 계산값이 totalLength에 담긴다.
        title.length + body.length // this(draft)가 생략되어 title은 draft.title과 같다 -> 2 + 2 = 4
    }
    val label: String = with(draft) { // with: run과 비슷하지만 객체를 인자로 넘겨 호출하는 방식
        // with의 블록도 마지막 식이 반환값이다. 여기서는 문자열을 만든다.
        "$title / $body" // 문자열 템플릿으로 "원두 / 본문" 생성
    }
    println("run의 계산 결과=$totalLength") // 4 출력
    println("with의 문자열 결과=$label") // 원두 / 본문 출력
    println("원본 제목 유지=${draft.title}") // 읽기만 했으므로 원본은 그대로 "원두"
}
