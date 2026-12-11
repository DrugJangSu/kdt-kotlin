package com.kdt.kotlin.lesson01

fun main() {
    for (number in 1..5) { // 1.2.3.4.5 // 1..<3 -> 1.2 // 3 downTo 1 -> 3,2,1 // 1..5 step 2 -> 1,3,5
        if (number == 2) {
            continue
        }
        if (number == 4) {
            break
        }
        println("선택한 번호=$number")
    }

    var remaining = 2

    while (remaining > 0) {
        println("남은 횟수=$remaining")
        remaining -= 1
    }

    for (number in 3 downTo 1) {
        println("역순=$number")
    }


}