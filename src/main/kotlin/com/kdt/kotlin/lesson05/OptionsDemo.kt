package com.kdt.kotlin.lesson05 // 이 파일이 속한 패키지

class CardOptions { // 카드 표시 설정을 담는 클래스
    var prefix: String = "게시글" // var: 나중에 바꿀 수 있는 말머리 문구 (기본값 "게시글")
    var showAuthor: Boolean = false // 작성자를 보여줄지 여부 (기본값 false)
}

fun configureCard(prefix: String, showAuthor: Boolean): CardOptions = // 설정값을 받아 CardOptions를 만들어 돌려주는 함수
    CardOptions().apply { // 객체를 만든 뒤 apply 블록 안에서 설정하고, 그 객체 자신을 반환
        // 왼쪽은 새 객체의 프로퍼티, 오른쪽은 함수에 전달한 인자다.
        this.prefix = prefix // this는 방금 만든 CardOptions 객체
        this.showAuthor = showAuthor // 인자로 받은 값을 객체의 프로퍼티에 대입
    }

fun main() { // 프로그램 시작점
    val options = configureCard("추천", true) // 말머리 "추천", 작성자 표시 true인 설정 객체 생성
    // 설정값을 출력하고 options와 같은 객체를 반환한다.
    val same = options.also { current -> // also: 객체를 current로 받아 작업(부가 동작)을 하고 객체 자신을 반환
        println("설정 확인=${current.prefix}, ${current.showAuthor}") // 현재 설정값 출력
    }
    println("같은 객체=${same === options}") // ===는 같은 객체(참조)인지 비교 -> true

    // also도 객체 변경을 막지는 않는다. 반환한 객체도 동일하다.
    options.also { it.prefix = "공지" } // 람다 인자가 하나면 it으로 부를 수 있다. 말머리를 "공지"로 변경
    println("원본의 변경된 문구=${options.prefix}") // 원본 객체가 바뀌었으므로 "공지" 출력

    val partial = CardOptions() // 기본값 상태의 새 설정 객체
    try { // 예외가 날 수 있는 코드를 감싼다
        partial.apply { // apply 블록 안에서는 this 없이 prefix로 바로 접근 가능
            // 뒤에서 실패해도 이 대입이 만든 변경은 남는다.
            prefix = "임시" // 말머리를 "임시"로 변경
            require(false) { "뒤쪽 설정 실패" } // 일부러 실패시켜 상태를 확인한다.
        }
    } catch (ex: IllegalArgumentException) { // require가 실패하면 던지는 예외를 여기서 처리
        println("설정 실패=${ex.message}") // 예외 메시지 출력 -> 뒤쪽 설정 실패
    }
    println("실패해도 남은 문구=${partial.prefix}") // 되돌려지지 않으므로 "임시"가 그대로 출력
}
