package com.kdt.kotlin.lesson02 // 이 파일이 속한 패키지

class SimplePost(val title: String, var body: String) // 생성자에 val/var를 쓰면 프로퍼티(속성)가 자동으로 만들어진다. title은 읽기 전용, body는 수정 가능

object PostRules { // 전체에서 하나만 쓰는 규칙 모음 객체
    const val MAX_TITLE = 20 // 제목 최대 글자 수 상수
}

interface Titled { // 인터페이스: "이런 기능/속성을 가져야 한다"는 약속(설계도)
    val title: String // 구현하는 클래스는 title을 반드시 가져야 한다
}


class DraftPost(title: String, val body: String) : Titled { // Titled 약속을 지키는 임시 글 클래스. title은 아래에서 따로 선언해서 val이 없다
    override var title: String = title // 인터페이스의 title을 구현(override). 생성자로 받은 값으로 초기화
        private set(value) { // 값을 바꾸는 setter를 클래스 내부 전용으로 막고, 바뀔 때 검사 로직을 넣는다
            validateTitle(value) // 새 값이 규칙에 맞는지 먼저 검사
            field = value // 통과하면 실제 저장소(field)에 값을 넣는다
        }

    init { // 객체가 만들어질 때 가장 먼저 실행되는 초기화 블록
        validateTitle(this.title) // 처음 받은 제목도 규칙에 맞는지 검사한다
    }

    fun rename(newTitle: String) { // 밖에서 제목을 바꾸는 유일한 통로
        title = newTitle // 이때 위의 setter가 동작해 검사가 이루어진다
    }

    private fun validateTitle(value: String) { // 클래스 안에서만 쓰는 검사 함수
        require(value.isNotBlank()) { "제목을 입력해 주세요." } // require: 조건이 거짓이면 IllegalArgumentException 발생. 공백뿐인 제목 금지
        require(value.length <= PostRules.MAX_TITLE) { "제목은 20자 이내로 입력해주세요." } // 20자 초과 금지
    }

}

data class PostSummary(val id: Long, override val title: String, val loginId: String) : Titled { // 글 요약 정보. data class라 equals/copy/toString 자동 생성
    val preview: String // 저장하지 않고 호출할 때마다 계산하는 프로퍼티
        get() = title.take(8) // 제목 앞 8글자만 잘라서 돌려준다

    companion object { // 클래스 이름으로 바로 부를 수 있는 공용 공간
        fun from(draft: DraftPost, id: Long, loginId: String): PostSummary = PostSummary(id, draft.title, loginId) // DraftPost를 요약본으로 변환하는 팩토리 함수
    }

}

enum class SaveState(val label: String) { // enum: 정해진 값들 중 하나만 가능한 타입
    NEW("작성 중"), // 첫 번째 값. 괄호 안은 label에 들어갈 글자
    SAVED("저장 완료") // 두 번째 값
}

fun stateMessage(state: SaveState): String = when (state) { // enum 값에 따라 메시지를 고른다
    SaveState.NEW -> "아직 저장하지 않았습니다." // NEW일 때
    SaveState.SAVED -> "저장했습니다." // SAVED일 때 (enum의 모든 경우를 적으면 else가 필요 없다)
}


fun main() { // 프로그램 시작점
    val draft = DraftPost("커피 원두 소개", "오늘 입고한 원두입니다.") // 임시 글 생성 (init에서 검사 통과)
    draft.rename("오늘의 원두") // 제목 변경
    val first = PostSummary.from(draft, 1L, "shop01") // 임시 글로부터 요약본 생성. 1L은 Long 타입 숫자 1
    val same = PostSummary(1L, "오늘의 원두", "shop01") // 같은 내용으로 직접 생성
    // 원본의 id와 작성자는 복사하고 새 요약의 제목만 바꾼다.
    val edited = first.copy(title = "내일의 원두") // 일부 값만 바꾼 새 객체
    println("같은 값: ${first == same}") // ==는 내용 비교. data class라 내용이 같으면 true
    println("같은 객체: ${first === same}") // ===는 같은 메모리의 객체인지 비교. 따로 만들었으니 false
    println("원본: ${first.title}, 복사본: ${edited.title}") // 원본은 그대로, 복사본만 제목이 다르다
    // 주 생성자에 선언한 프로퍼티 순서로 세 값을 꺼낸다.
    val (id, title, loginId) = first // 구조 분해: 객체 속 값을 한 번에 여러 변수에 나눠 담는다
    println("$id / $title / $loginId") // 꺼낸 값 출력

    println("미리보기: ${first.preview}") // 제목 앞 8글자
    println("상태: ${SaveState.SAVED.label}") // enum에 붙은 label 값
    println(stateMessage(SaveState.SAVED)) // 상태에 맞는 메시지

    try { // 오류가 날 수 있는 코드를 감싼다
        draft.rename("   ") // 공백뿐인 제목 -> require에서 예외 발생
    } catch (e: IllegalArgumentException) { // 그 예외를 여기서 잡아 프로그램이 멈추지 않게 한다
        println("변경 거절: ${e.message}") // 예외에 담긴 메시지 출력
    }
    println("거절 후 제목: ${draft.title}") // 변경이 거절됐으므로 이전 제목 그대로

}
