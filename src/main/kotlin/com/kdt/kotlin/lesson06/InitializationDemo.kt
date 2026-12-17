package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

class ConsoleSession { // 로그인 정보를 담는 콘솔 세션 클래스
    // 생성 시 값이 없으며, 첫 읽기 전에 값을 대입해야 하는 프로퍼티다.
    lateinit var loginId: String // lateinit: 나중에 값을 넣겠다고 약속하는 var (String처럼 null 불가 타입에 사용)

    // 첫 읽기에서 계산한 인사말을 보관하고 이후 읽기에는 같은 결과를 사용한다.
    val firstGreeting: String by lazy { // by lazy: 처음 읽을 때 딱 한 번만 계산하고 결과를 저장해 둔다
        println("처음 인사말 계산") // 계산이 실제로 일어난 순간을 확인하는 출력 (한 번만 보인다)
        "안녕하세요, $loginId" // 블록의 마지막 식이 저장되는 값이다
    }

    val currentGreeting: String // 값을 저장하지 않는 프로퍼티
        // 현재 loginId를 읽어 호출할 때마다 인사말을 만든다.
        get() = "안녕하세요, $loginId" // 읽을 때마다 getter가 새로 실행되어 최신 loginId가 반영된다

    fun isReady(): Boolean = this::loginId.isInitialized // loginId에 값이 이미 대입됐는지 확인 (lateinit 전용 검사)
}

fun main() { // 프로그램 시작점
    val session = ConsoleSession() // 세션 객체 생성 (이때 loginId는 아직 비어 있다)
    println("대입 전 초기화 여부=${session.isReady()}") // 아직 대입 전이므로 false
    try { // 예외가 날 수 있는 코드를 감싼다
        println(session.loginId) // 값을 넣기 전에 읽으면 예외가 발생한다
    } catch (ex: UninitializedPropertyAccessException) { // lateinit을 초기화 전에 읽을 때 나는 예외
        println("대입 전에 읽어서 실패") // 프로그램이 멈추지 않고 안내 문구 출력
    }

    session.loginId = "shop01" // 이제 loginId에 값을 대입
    println("대입 후 초기화 여부=${session.isReady()}") // 대입 후이므로 true
    println(session.firstGreeting) // 처음 읽기: "처음 인사말 계산" 출력 후 "안녕하세요, shop01"
    session.loginId = "shop02" // loginId를 바꿔도
    println("lazy 재사용=${session.firstGreeting}") // lazy는 저장된 값을 재사용 -> 여전히 "안녕하세요, shop01"
    println("getter 재계산=${session.currentGreeting}") // getter는 매번 계산 -> "안녕하세요, shop02"
}
