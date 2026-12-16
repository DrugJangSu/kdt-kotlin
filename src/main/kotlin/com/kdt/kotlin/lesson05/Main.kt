package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.DraftPost // lesson02의 DraftPost 클래스 사용

fun displayName(raw: String?): String = // null 가능한 입력을 받아 항상 문자열을 돌려주는 함수
    // 입력을 정리해 사용할 문자열이 남는지 확인하고, 없으면 표시 문구를 반환한다.
    raw?.trim()?.takeIf { it.isNotEmpty() } ?: "이름 없음" // null이거나 공백뿐이면 null이 되어 ?: 오른쪽 문구 사용

fun titleOrMessage(id: Long?, title: String?): String { // 번호와 제목이 둘 다 있어야 조합하는 함수
    val foundId = id ?: return "게시글 번호 없음" // id가 null이면 안내 문구를 반환하며 함수 종료
    val foundTitle = title ?: return "제목 없음" // title이 null이면 안내 문구를 반환하며 함수 종료
    return "#$foundId: $foundTitle" // 둘 다 있으면 "#번호: 제목" 형태의 문자열 반환
}

fun main() { // 프로그램 시작점
    println(displayName(null)) // null 입력 -> 이름 없음
    println(displayName("  ")) // 공백만 있는 입력 -> 이름 없음
    println(displayName("  shop01  ")) // 앞뒤 공백이 제거되어 shop01 출력
    println(titleOrMessage(null, "커피")) // id가 null이므로 게시글 번호 없음 출력

    // 만든 객체의 제목을 변경한 뒤 그 객체를 draft에 담는다.
    val draft = DraftPost("처음 제목", "본문").apply { // apply: 블록 안에서 객체를 설정하고 객체 자신을 반환
        rename("수정한 제목") // this(DraftPost)의 rename 함수를 호출해 제목 변경
    }
    // let은 길이, also는 기존 객체, run은 조합한 문자열을 돌려준다.
    val titleLength: Int = draft.let { post -> post.title.length } // let: 객체를 post로 받아 블록의 마지막 값(제목 길이) 반환
    val sameDraft: DraftPost = draft.also { post -> println("제목 확인=${post.title}") } // also: 출력 같은 부가 작업 후 객체 자신 반환
    val line: String = draft.run { "$title / $body" } // run: this로 접근해 "제목 / 본문" 문자열 반환

    println("제목 길이=$titleLength") // 수정한 제목의 글자 수 출력
    println("같은 객체=${sameDraft === draft}") // ===로 같은 객체인지 비교 -> true
    println(line) // 수정한 제목 / 본문 출력
    println(with(draft) { title }) // with: run과 같은 역할이지만 객체를 인자로 넘겨 호출, 제목 출력
}
