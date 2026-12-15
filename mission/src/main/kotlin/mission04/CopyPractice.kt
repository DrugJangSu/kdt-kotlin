package lesson04

import com.kdt.kotlin.lesson02.DraftPost

fun main() {
    val source = mutableListOf(
        DraftPost("공지 1", "본문 1"),
        DraftPost("공지 2", "본문 2"),
    )
    val readOnly: List<DraftPost> = source
    val snapshot: List<DraftPost> = source.toList()

    // 1) source에 새 글 추가
    source.add(DraftPost("공지 3", "본문 3"))
    println("readOnly 건수=${readOnly.size}")
    println("snapshot 건수=${snapshot.size}")

    // 2) 원소 객체의 제목 변경
    source[0].rename("수정한 공지 1")
    println("readOnly 첫 제목=${readOnly[0].title}")
    println("snapshot 첫 제목=${snapshot[0].title}")

    // 3) 참조 비교
    println("목록 같은 객체=${source === snapshot}")
    println("첫 원소 같은 객체=${source[0] === snapshot[0]}")

    // 4) toMutableList로 별도 가변 목록 생성
    val editableCopy = source.toMutableList()
    editableCopy.clear()
    println("수정용 복사본 건수=${editableCopy.size}")
    println("원본 건수 유지=${source.size}")

    // 5) toMutableList의 원소도 공유함을 확인
    val editableCopy2 = source.toMutableList()
    editableCopy2[0].rename("복사본에서 바꾼 제목")
    println("원본 첫 제목=${source[0].title}")

    // 6) var로 재대입 가능함을 확인
    var current: List<DraftPost> = source
    current = snapshot
    println("재대입 후 건수=${current.size}")
}