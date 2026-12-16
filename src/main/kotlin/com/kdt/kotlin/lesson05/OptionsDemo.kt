package com.kdt.kotlin.lesson05

class CardOptions {
    var prefix: String = "게시글"
    var showAuthor: Boolean = false
}

fun configureCard(prefix: String, showAuthor: Boolean): CardOptions =
    CardOptions().apply {
        // 왼쪽은 새 객체의 프로퍼티, 오른쪽은 함수에 전달한 인자다.
        this.prefix = prefix
        this.showAuthor = showAuthor
    }

fun main() {
    val options = configureCard("추천", true)
    // 설정값을 출력하고 options와 같은 객체를 반환한다.
    val same = options.also { current ->
        println("설정 확인=${current.prefix}, ${current.showAuthor}")
    }
    println("같은 객체=${same === options}")

    // also도 객체 변경을 막지는 않는다. 반환한 객체도 동일하다.
    options.also { it.prefix = "공지" }
    println("원본의 변경된 문구=${options.prefix}")

    val partial = CardOptions()
    try {
        partial.apply {
            // 뒤에서 실패해도 이 대입이 만든 변경은 남는다.
            prefix = "임시"
            require(false) { "뒤쪽 설정 실패" } // 일부러 실패시켜 상태를 확인한다.
        }
    } catch (ex: IllegalArgumentException) {
        println("설정 실패=${ex.message}")
    }
    println("실패해도 남은 문구=${partial.prefix}")
}