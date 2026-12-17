package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

// 일반 제네릭 함수는 호출자가 넘긴 Class 객체로 이름을 읽는다.
fun <T> nameFrom(type: Class<T>): String = type.simpleName // 제네릭 T는 실행 시 지워지므로 Class 객체를 직접 받아 클래스 이름을 읽는다

// 호출 지점의 구체적인 타입으로 클래스 정보를 읽을 수 있다.
inline fun <reified T> typeName(): String = T::class.java.simpleName // inline + reified: 타입 T를 실행 시에도 유지해서 Class 객체 없이 이름을 읽는다

fun main() { // 프로그램 시작점
    println("클래스를 인자로 전달=${nameFrom(BridgeSummary::class.java)}") // 클래스 정보를 직접 넘긴다 -> BridgeSummary
    println("타입 인자로 전달=${typeName<BridgeSummary>()}") // <>에 타입만 적으면 된다 -> BridgeSummary
}
