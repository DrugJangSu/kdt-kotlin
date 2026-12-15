package com.kdt.kotlin.lesson02 // 이 파일이 속한 패키지

// ── A. 상속과 재정의 ──
open class Label { // 코틀린 클래스는 기본이 상속 불가. open을 붙여야 부모가 될 수 있다
    open fun text(): String = "일반" // open: 자식이 바꿔 쓸(재정의) 수 있는 함수
}

class NoticeLabel : Label() { // Label을 상속. 부모 생성자를 Label()로 호출한다
    override fun text(): String = "공지" // 부모의 text()를 "공지"로 재정의
}

// ── B. 인터페이스 기본 구현 + 추상 클래스 ──
interface NoticeView { // 공지 화면에 대한 약속
    fun render(): String // 몸체가 없는 함수: 구현 클래스가 반드시 만들어야 한다
    // 구현 클래스에서 별도로 작성하지 않아도 사용할 수 있는 기본 구현이다.
    fun preview(): String = render().take(4) // render() 결과의 앞 4글자. 기본 구현이 있다
}

abstract class BaseNotice(protected val title: String) : NoticeView { // abstract: 직접 객체를 못 만들고 상속용으로만 쓰는 클래스. protected는 자식까지만 접근 허용
    // 출력에 쓸 분류 이름은 하위 클래스가 정한다.
    abstract val category: String // 값이 없는 추상 프로퍼티. 자식이 꼭 채워야 한다
    override fun render(): String = "$category: $title" // 인터페이스의 render를 여기서 공통으로 구현
}

class SystemNotice(title: String) : BaseNotice(title) { // 시스템 공지. 받은 title을 부모에게 넘긴다
    override val category: String = "시스템" // 분류 이름 지정
    fun hasTitle(): Boolean = title.isNotBlank() // 부모의 protected title을 자식에서 사용 가능
}

class RegularNotice(title: String) : BaseNotice(title) { // 일반 공지
    override val category: String = "일반" // 분류 이름 지정
}

fun main() { // 프로그램 시작점
    // 변수 타입이 Label이어도 text()는 실제 객체의 재정의된 구현을 호출한다.
    val label: Label = NoticeLabel() // 부모 타입 변수에 자식 객체를 담을 수 있다
    println("재정의한 결과: ${label.text()}") // "공지" 출력 (다형성)

    val notice = SystemNotice("점검 안내") // 시스템 공지 생성
    // 인터페이스 타입에서는 render와 preview를 호출할 수 있다.
    val view: NoticeView = notice // 인터페이스 타입으로 가리킨다
    println(view.render()) // "시스템: 점검 안내"
    println("기본 미리보기: ${view.preview()}") // 앞 4글자 "시스템: "
    println("제목 있음: ${notice.hasTitle()}") // SystemNotice 타입이라 hasTitle()도 호출 가능 -> true

    val other: BaseNotice = RegularNotice("신규 원두") // 추상 클래스 타입으로 일반 공지를 담는다
    println(other.render()) // "일반: 신규 원두"
}
