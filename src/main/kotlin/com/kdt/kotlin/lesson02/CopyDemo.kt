package com.kdt.kotlin.lesson02

class AuthorName(var nickname: String)

data class PostCard(val title: String, val author: AuthorName)

fun main() {
    val original = PostCard("원두 소개", AuthorName("판매자"))
    // author를 새로 전달하지 않았으므로 두 카드가 같은 작성자 객체를 읽는다.
    val copied = original.copy(title = "드립 커피")

    // 같은 작성자 객체의 nickname을 바꾸므로 원본 카드에서도 바뀐 값을 읽는다.
    copied.author.nickname = "변경된 판매자"
    println("원본 작성자: ${original.author.nickname}")
    println("작성자 객체 공유: ${original.author === copied.author}")

    // 수정 가능한 작성자 객체도 새로 만들면 서로 다른 객체를 사용한다.
    val separated = original.copy(author = AuthorName(original.author.nickname))
    separated.author.nickname = "별도 작성자"
    println("원본 작성자 유지: ${original.author.nickname}")
    println("별도 복사본 작성자: ${separated.author.nickname}")
}