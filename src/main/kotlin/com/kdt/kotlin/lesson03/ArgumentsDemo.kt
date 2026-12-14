package com.kdt.kotlin.lesson03

// 정수 여러 개를 받으며 함수 안에서는 values를 정수 배열처럼 순회한다.
fun total(vararg values: Int): Int {
    var result = 0
    for (value in values) {
        result += value
    }
    return result
}

// String 가변 인자는 함수 안에서 문자열 원소를 담은 배열로 읽는다.
fun printTitles(vararg titles: String) {
    titles.forEach(::println)
}

fun main() {
    val numbers = intArrayOf(1, 2)
    println("직접 전달한 합계: ${total(1, 2, 3)}")
    // *는 이미 가진 배열의 각 원소를 개별 인자로 전달한다.
    println("배열을 전달한 합계: ${total(*numbers)}")
    println("인자가 없을 때 합계: ${total()}")

    val titles: Array<String> = arrayOf("원두", "드립")
    println("문자열 배열 펼치기:")
    printTitles(*titles)
    // 별도로 만든 배열: 같은 객체인지를 묻는 비교와 원소 비교를 나눠 본다.
    val sameValues: Array<String> = arrayOf("원두", "드립")
    println("배열 객체 동일=${titles === sameValues}")
    println("배열 내용 비교=${titles.contentEquals(sameValues)}")
}