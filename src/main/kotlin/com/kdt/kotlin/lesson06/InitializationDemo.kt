package com.kdt.kotlin.lesson06

class ConsoleSession {
    // 생성 시 값이 없으며, 첫 읽기 전에 값을 대입해야 하는 프로퍼티다.
    lateinit var loginId: String

    // 첫 읽기에서 계산한 인사말을 보관하고 이후 읽기에는 같은 결과를 사용한다.
    val firstGreeting: String by lazy {
        println("처음 인사말 계산")
        "안녕하세요, $loginId"
    }

    val currentGreeting: String
        // 현재 loginId를 읽어 호출할 때마다 인사말을 만든다.
        get() = "안녕하세요, $loginId"

    fun isReady(): Boolean = this::loginId.isInitialized
}

fun main() {
    val session = ConsoleSession()
    println("대입 전 초기화 여부=${session.isReady()}")
    try {
        println(session.loginId)
    } catch (ex: UninitializedPropertyAccessException) {
        println("대입 전에 읽어서 실패")
    }

    session.loginId = "shop01"
    println("대입 후 초기화 여부=${session.isReady()}")
    println(session.firstGreeting)
    session.loginId = "shop02"
    println("lazy 재사용=${session.firstGreeting}")
    println("getter 재계산=${session.currentGreeting}")
}