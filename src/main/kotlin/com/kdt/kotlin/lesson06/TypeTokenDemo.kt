package com.kdt.kotlin.lesson06

// 일반 제네릭 함수는 호출자가 넘긴 Class 객체로 이름을 읽는다.
fun <T> nameFrom(type: Class<T>): String = type.simpleName

// 호출 지점의 구체적인 타입으로 클래스 정보를 읽을 수 있다.
inline fun <reified T> typeName(): String = T::class.java.simpleName

fun main() {
    println("클래스를 인자로 전달=${nameFrom(BridgeSummary::class.java)}")
    println("타입 인자로 전달=${typeName<BridgeSummary>()}")
}