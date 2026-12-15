package com.kdt.kotlin.lesson01 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    val loginId = "shop01" // val: 바꿀 수 없는 값. 타입은 String으로 추론된다
    var page = 0 // var: 바꿀 수 있는 값
    page += 1 // page = page + 1. 이제 page는 1
//    loginId = "shop02" <- 에러  (val은 다시 대입할 수 없다)

    val count: Int = 20 // 정수 20

    val limit: Long = count.toLong() // Int -> Long 으로 명시적 변환

    println("작성자=$loginId, page=$page") // $이름 으로 변수 값을 문자열에 넣는다
    println("Long으로 반환한 값=$limit") // 변환된 값 출력
    println("정수 나눗셈=${5/2}") // 정수끼리 나누면 소수점이 버려져 2가 나온다
    println("실수 나눗셈=${5.toDouble() / 2}") // 한쪽이 실수(Double)면 2.5가 나온다
    println("문자열 안에서 계산= ${page + 1}") // ${ } 안에는 계산식도 넣을 수 있다 (결과 2)
    println("계산하지 않는 문자열= $page + 1") // $page만 값으로 바뀌고 "+ 1"은 그냥 글자라서 "1 + 1"이 출력된다

//    val nickname: String = null <- 에러  (일반 String에는 null을 못 넣는다)
    // 이런 경우 아래처럼 한다.
    val nickname: String? = null // 타입 뒤에 ?를 붙이면 null(값 없음)도 담을 수 있다

    val length: Int? = nickname?.length // ?. : nickname이 null이면 길이를 구하지 않고 null을 돌려준다(안전 호출)

    val displayLength: Int = nickname?.length ?: 0 // ?: (엘비스 연산자): 왼쪽이 null이면 오른쪽 값 0을 대신 쓴다

    nickname.isNullOrBlank() // null이거나 비었거나 공백뿐이면 true를 돌려주는 함수
}
