package com.kdt.kotlin.lesson02

class SimplePost(val title:String, var body:String)

fun main() {
    val post = SimplePost("원두", "처음 본문")

    println("제목=${post.title}")
    println("변경 전 본문=${post.body}")
    post.body = "수정한 본문"
    println("변경 후 본문=${post.body}")

    val draft = DraftPost("커피 원두 소개", "오늘 입고한 원두입니다.")
    println(draft.title)
    println(draft.body)

}