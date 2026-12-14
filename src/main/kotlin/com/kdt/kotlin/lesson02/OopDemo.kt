package com.kdt.kotlin.lesson02

// ── A. 상속과 재정의 ──
open class Label {
    open fun text(): String = "일반"
}

class NoticeLabel : Label() {
    override fun text(): String = "공지"
}

// ── B. 인터페이스 기본 구현 + 추상 클래스 ──
interface NoticeView {
    fun render(): String
    // 구현 클래스에서 별도로 작성하지 않아도 사용할 수 있는 기본 구현이다.
    fun preview(): String = render().take(4)
}

abstract class BaseNotice(protected val title: String) : NoticeView {
    // 출력에 쓸 분류 이름은 하위 클래스가 정한다.
    abstract val category: String
    override fun render(): String = "$category: $title"
}

class SystemNotice(title: String) : BaseNotice(title) {
    override val category: String = "시스템"
    fun hasTitle(): Boolean = title.isNotBlank()
}

class RegularNotice(title: String) : BaseNotice(title) {
    override val category: String = "일반"
}

fun main() {
    // 변수 타입이 Label이어도 text()는 실제 객체의 재정의된 구현을 호출한다.
    val label: Label = NoticeLabel()
    println("재정의한 결과: ${label.text()}")

    val notice = SystemNotice("점검 안내")
    // 인터페이스 타입에서는 render와 preview를 호출할 수 있다.
    val view: NoticeView = notice
    println(view.render())
    println("기본 미리보기: ${view.preview()}")
    println("제목 있음: ${notice.hasTitle()}")

    val other: BaseNotice = RegularNotice("신규 원두")
    println(other.render())
}