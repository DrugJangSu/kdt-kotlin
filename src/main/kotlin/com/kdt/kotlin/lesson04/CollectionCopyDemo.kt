package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.DraftPost // lesson02의 DraftPost 사용

fun main() { // 프로그램 시작점
    val draft = DraftPost("처음 제목", "본문") // 제목과 본문을 가진 초안 글 하나를 만든다
    val source = mutableListOf(draft) // mutableListOf: 원소를 추가/삭제할 수 있는 수정 가능한 목록 (draft 1개가 든 상태)
    val readOnly : List<DraftPost> = source // 같은 목록을 읽기 전용 타입으로 본다. 복사가 아니라 같은 목록이라, source가 바뀌면 readOnly에도 그대로 보인다
    val snapShot : List<DraftPost> = source.toList() // toList: 원소를 복사해 새 목록을 만든다. 이후 source에 추가/삭제해도 snapShot은 변하지 않는다 (목록 안의 draft 객체 자체는 같은 것)

    source.add(DraftPost("추가 글", "본문")) // add: 수정 가능한 source 목록에 글을 하나 추가한다 (source는 이제 2건)
    println("같은 목록을 읽는 건수=${readOnly.size}") // readOnly는 source와 같은 목록이라 추가된 글이 보인다 -> 2
    println("복사해 둔 목록 건수=${snapShot.size}") // snapShot은 추가 전에 복사해 둔 목록이라 변하지 않는다 -> 1

    draft.rename("수정한 제목") // draft 객체 자체의 제목을 바꾼다 (목록이 아니라 안에 든 객체를 수정)
    println("복사한 목록의 제목=${snapShot[0].title}") // 목록은 복사했어도 안의 객체는 같은 draft라서 바뀐 제목이 보인다 -> 수정한 제목
    println("원소 객체는 같은가=${source[0] === snapShot[0]}") // ===: 값이 같은지가 아니라 완전히 같은 객체(같은 메모리)인지 비교한다 -> true
}
