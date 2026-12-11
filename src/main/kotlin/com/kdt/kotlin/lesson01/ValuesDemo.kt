package com.kdt.kotlin.lesson01

fun main() {
    val loginId = "shop01"
    var page = 0
    page += 1
//    loginId = "shop02" <- 에러

    val count: Int = 20

    val limit: Long = count.toLong()

    println("작성자=$loginId, page=$page")
    println("Long으로 반환한 값=$limit")
    println("정수 나눗셈=${5/2}")
    println("실수 나눗셈=${5.toDouble() / 2}")
    println("문자열 안에서 계산= ${page + 1}")
    println("계산하지 않는 문자열= $page + 1")

//    val nickname: String = null <- 에러
    // 이런 경우 아래처럼 한다.
    val nickname: String? = null

    val length: Int? = nickname?.length

    val displayLength: Int = nickname?.length ?: 0

    nickname.isNullOrBlank()
}