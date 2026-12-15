package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.DraftPost // lesson02의 DraftPost 사용

fun main() { // 프로그램 시작점
    val draft = DraftPost("처음 제목", "본문") // 제목과 본문을 가진 초안 글 하나를 만든다
    val source = mutableListOf(draft) // mutableListOf: 원소를 추가/삭제할 수 있는 수정 가능한 목록 (draft 1개가 든 상태)
    val readOnly : List<DraftPost> = source // 같은 목록을 읽기 전용 타입으로 본다. 복사가 아니라 같은 목록이라, source가 바뀌면 readOnly에도 그대로 보인다
    val snapShot : List<DraftPost> = source.toList() // toList: 원소를 복사해 새 목록을 만든다. 이후 source에 추가/삭제해도 snapShot은 변하지 않는다 (목록 안의 draft 객체 자체는 같은 것)
}
