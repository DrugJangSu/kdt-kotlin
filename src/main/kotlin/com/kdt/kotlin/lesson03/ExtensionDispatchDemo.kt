package com.kdt.kotlin.lesson03

import com.kdt.kotlin.lesson02.PostSummary
import com.kdt.kotlin.lesson02.Titled

fun Titled.kind(): String = "제목이 있는 타입"
fun PostSummary.kind(): String = "게시글 요약"

fun main() {
    val post: PostSummary = PostSummary(13L, "드립", "shop01")
    // 같은 객체를 Titled 타입으로 가리킨다. 이 변수의 확장 함수는 Titled 버전이 선택된다.
    val titled: Titled = post

    println("PostSummary로 읽기=${post.kind()}")
    println("Titled로 읽기=${titled.kind()}")
    println("실제 객체는 같음=${post === titled}")
}