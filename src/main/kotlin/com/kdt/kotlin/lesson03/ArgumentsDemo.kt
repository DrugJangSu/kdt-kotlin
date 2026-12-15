package com.kdt.kotlin.lesson03 // 이 파일이 속한 패키지

// 정수 여러 개를 받으며 함수 안에서는 values를 정수 배열처럼 순회한다.
fun total(vararg values: Int): Int { // vararg: 같은 타입의 인자를 개수 제한 없이 받는다
    var result = 0 // 합계를 담을 변수
    for (value in values) { // 받은 값을 하나씩 꺼내서
        result += value // 합계에 더한다
    }
    return result // 합계를 돌려준다
}

// String 가변 인자는 함수 안에서 문자열 원소를 담은 배열로 읽는다.
fun printTitles(vararg titles: String) { // 문자열을 여러 개 받는 함수. 반환값이 없으면 Unit(생략 가능)
    titles.forEach(::println) // 각 원소마다 println을 호출한다. ::println은 함수 자체를 넘기는 표기
}

fun main() { // 프로그램 시작점
    val numbers = intArrayOf(1, 2) // 정수 배열 [1, 2]
    println("직접 전달한 합계: ${total(1, 2, 3)}") // 값을 쉼표로 나열해 전달 -> 6
    // *는 이미 가진 배열의 각 원소를 개별 인자로 전달한다.
    println("배열을 전달한 합계: ${total(*numbers)}") // *(스프레드 연산자)로 배열을 펼쳐 전달 -> 3
    println("인자가 없을 때 합계: ${total()}") // 인자가 0개여도 가능 -> 0

    val titles: Array<String> = arrayOf("원두", "드립") // 문자열 배열
    println("문자열 배열 펼치기:") // 안내 문구
    printTitles(*titles) // 배열을 펼쳐서 전달
    // 별도로 만든 배열: 같은 객체인지를 묻는 비교와 원소 비교를 나눠 본다.
    val sameValues: Array<String> = arrayOf("원두", "드립") // 내용은 같지만 별도로 만든 배열
    println("배열 객체 동일=${titles === sameValues}") // 서로 다른 객체라 false
    println("배열 내용 비교=${titles.contentEquals(sameValues)}") // 안의 내용이 같은지 비교 -> true
}
