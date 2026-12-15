package com.kdt.kotlin.lesson03 // 이 파일이 속한 패키지

import com.kdt.kotlin.lesson02.PostSummary // 다른 패키지의 클래스를 가져와 쓰겠다는 선언
import com.kdt.kotlin.lesson02.Titled // 마찬가지로 인터페이스를 가져온다

fun Titled.kind(): String = "제목이 있는 타입" // 확장 함수: 기존 타입(Titled)에 새 함수를 덧붙인 것처럼 쓴다
fun PostSummary.kind(): String = "게시글 요약" // PostSummary 전용 확장 함수. 이름이 같아도 받는 타입이 다르다

fun main() { // 프로그램 시작점
    val post: PostSummary = PostSummary(13L, "드립", "shop01") // 게시글 요약 객체 생성
    // 같은 객체를 Titled 타입으로 가리킨다. 이 변수의 확장 함수는 Titled 버전이 선택된다.
    val titled: Titled = post // 같은 객체를 Titled라는 이름표로 가리킨다

    println("PostSummary로 읽기=${post.kind()}") // 변수의 선언된 타입이 PostSummary라 "게시글 요약"
    println("Titled로 읽기=${titled.kind()}") // 선언된 타입이 Titled라 "제목이 있는 타입" (확장 함수는 실제 객체가 아니라 변수 타입으로 정해진다)
    println("실제 객체는 같음=${post === titled}") // 가리키는 객체는 하나뿐이라 true
}
