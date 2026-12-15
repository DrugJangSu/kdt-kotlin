package com.kdt.kotlin.lesson01 // 이 파일이 속한 패키지

fun main() { // 프로그램 시작점
    for (number in 1..5) { // 1.2.3.4.5 // 1..<3 -> 1.2 // 3 downTo 1 -> 3,2,1 // 1..5 step 2 -> 1,3,5
        // 위 줄: 1부터 5까지(5 포함) number에 하나씩 담아 반복한다
        if (number == 2) { // number가 2라면
            continue // 이번 차례만 건너뛰고 다음 숫자로 넘어간다
        }
        if (number == 4) { // number가 4라면
            break // 반복문 자체를 완전히 끝낸다
        }
        println("선택한 번호=$number") // 문자열 안에서 $변수 로 값을 끼워 넣는다 (1, 3만 출력됨)
    }

    var remaining = 2 // 남은 횟수. 값이 바뀌어야 해서 var 사용

    while (remaining > 0) { // 조건이 참인 동안 계속 반복한다
        println("남은 횟수=$remaining") // 현재 남은 횟수 출력
        remaining -= 1 // remaining = remaining - 1 과 같다. 안 줄이면 무한 반복!
    }

    for (number in 3 downTo 1) { // 3, 2, 1 처럼 거꾸로 반복한다
        println("역순=$number") // 역순 출력
    }


}
