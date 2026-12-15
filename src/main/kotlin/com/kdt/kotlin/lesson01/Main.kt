package com.kdt.kotlin.lesson01 // 이 파일이 속한 폴더(패키지) 이름

fun main() { // 프로그램이 시작되는 지점. 실행하면 여기부터 한 줄씩 실행된다
    println("코틀린 실행 성공") // 화면에 글자를 출력하고 줄바꿈한다
    println("good") // 한 번 더 출력

    val loginId: String = "shop01" // val: 한 번 정하면 바꿀 수 없는 변수. 타입(String=문자열)을 직접 적었다
    // 변수예약어 변수이름
    var isGood: Boolean = false // var: 나중에 값을 바꿀 수 있는 변수. Boolean은 true/false만 담는다

    val count = 20 // 타입을 안 적어도 20을 보고 Int(정수)로 알아서 판단한다(타입 추론)

    val limit: Long = count.toLong() // Int를 더 큰 정수 타입 Long으로 직접 변환한다(자동 변환은 안 됨)

}
