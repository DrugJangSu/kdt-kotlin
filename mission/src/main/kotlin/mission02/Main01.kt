package mission02 // 이 파일이 속한 패키지

object PostRules { // 규칙 모음 객체(하나만 존재)
    const val MAX_TITLE = 20 // 제목 최대 글자 수
}

class Post(title: String, val body: String) { // 글 클래스. title은 아래에서 따로 선언하므로 val이 없다
    var title: String = title // 제목 프로퍼티. 생성자로 받은 값으로 시작
        private set(value) { // 바깥에서는 직접 못 바꾸고, 바뀔 때마다 검사한다
            validateTitle(value) // 규칙 검사
            field = value // 통과하면 실제로 저장
        }

    init { // 객체 생성 시 가장 먼저 실행
        validateTitle(this.title) // 처음 제목도 검사
    }

    fun rename(newTitle: String) { // 제목을 바꾸는 공식 통로
        title = newTitle // setter가 동작해 검사 후 저장
    }

    private fun validateTitle(value: String) { // 클래스 내부 전용 검사 함수
        require(value.isNotBlank()) { "제목을 입력해 주세요." } // 공백이면 IllegalArgumentException 발생
        require(value.length <= PostRules.MAX_TITLE) { "제목은 20자 이내로 입력해 주세요." } // 20자 초과면 예외 발생
    }
}

fun safeUpdateTitle(post: Post, input: Any?): String { // 어떤 값이 들어와도 안전하게 제목 변경을 시도하고 결과 메시지를 돌려주는 함수
    if (input == null) { // null이면
        return "제목이 없습니다." // 바로 메시지를 돌려주고 끝
    }
    if (input !is String) { // 문자열이 아니면 (예: 숫자)
        return "문자열이 아닙니다." // 바로 메시지를 돌려주고 끝
    }

    return try { // try도 값을 돌려주는 식으로 쓸 수 있다
        post.rename(input) // 여기서는 input이 String임이 확실해 바로 전달 가능(스마트 캐스트)
        "변경 완료: ${post.title}" // 성공하면 이 문자열이 반환값
    } catch (ex: IllegalArgumentException) { // 검사에 실패해 예외가 나면
        "검증 실패: ${ex.message}" // 이 문자열이 반환값
    }
}

fun main() { // 프로그램 시작점
    val post = Post("원두 소개", "처음 작성한 본문입니다.") // 글 생성
    println("초기 제목: ${post.title}") // 처음 제목 출력

    val inputs = listOf<Any?>( // 어떤 타입이든(null 포함) 담을 수 있는 목록
        "오늘의 커피", // 정상 입력
        null, // 값 없음
        42, // 숫자(문자열 아님)
        "   ", // 공백뿐
        "이 제목은 스무 자를 확실히 넘기는 아주 긴 제목입니다", // 길이 초과
        "커피" // 정상 입력
    )

    for (input in inputs) { // 입력을 하나씩 시도
        println(safeUpdateTitle(post, input)) // 결과 메시지 출력
        println("현재 제목: ${post.title}") // 실패하면 이전 제목이 유지되는지 확인
    }
}
