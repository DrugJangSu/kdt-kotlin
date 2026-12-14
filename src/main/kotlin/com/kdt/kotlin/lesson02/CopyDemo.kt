package com.kdt.kotlin.lesson02

class AuthorName(var nickname: String)

data class PostCard(val title: String, val author: AuthorName)

fun main() {
    val original = PostCard("원두 소개", AuthorName("판매자"))
    val copied = original.copy(title = "드립 커피")

    copied.author.nickname = "변경된 판매자"
    println("원본 작성자: ${original.author.nickname}")
    println("작성자 객체 공유: ${original.author === copied.author}")
}