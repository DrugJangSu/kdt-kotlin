package com.kdt.kotlin.lesson04 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    val numbers = listOf(1,2,3,4) // 숫자 4개가 든 읽기 전용 목록
    var eagerChecks = 0 // filter가 조건을 몇 번 검사했는지 세는 변수 (var: 값을 바꿀 수 있다)

    val eager = numbers.filter { number -> // 일반 목록은 단계마다 목록 전체를 처리하고 다음 단계로 넘긴다 (즉시 계산)
        eagerChecks += 1 // 검사할 때마다 1씩 늘린다 -> 4개를 모두 검사하므로 4가 된다
        number % 2 == 0 // 2로 나눈 나머지가 0이면 짝수 -> true인 2, 4만 남는다
    }.map {it * 10}.take(1) // map: 남은 값에 10을 곱한다 -> [20, 40], take(1): 앞에서 1개만 가져온다 -> [20]

    println("일반 목록 결과=$eager") // 최종 결과 출력 -> [20]
    println("일반 목록 검사 횟수=$eagerChecks") // 일반 목록은 4개를 모두 검사했다 -> 4

    var lazyChecks = 0 // 시퀀스에서 filter가 조건을 몇 번 검사했는지 세는 변수
    val pending = numbers.asSequence().filter {number -> // asSequence: 목록을 시퀀스로 바꾼다. 시퀀스는 최종 연산을 부르기 전까지 계산하지 않고 계획만 세운다 (지연 계산)
        lazyChecks += 1 // 검사할 때마다 1씩 늘린다
        number % 2 == 0 // 짝수인지 검사한다
    }.map {it * 10}.take(1) // 여기까지는 "짝수를 골라 10배 하고 1개만" 이라는 계획일 뿐, 아직 아무것도 실행되지 않았다

    println("최종 연산 전 검사 횟수=$lazyChecks") // 아직 계산이 시작되지 않았으므로 -> 0
    val result = pending.toList() // toList: 최종 연산. 이때 비로소 계산이 실행된다. 1(홀수 탈락), 2(짝수 통과)까지만 보고 1개를 채우면 멈춘다
    println("시퀀스 결과=$result") // 결과는 일반 목록과 같다 -> [20]
    println("검사 횟수=$lazyChecks") // 일반 목록은 4번이었지만 시퀀스는 필요한 만큼만 검사했다 -> 2
}
