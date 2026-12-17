package com.kdt.kotlin.lesson06

import com.kdt.kotlin.lesson02.PostSummary

sealed interface LookupResult {
    data class Found(val post: PostSummary) : LookupResult
    // 조회할 게시글이 없을 때는 함께 넘길 데이터가 없다.
    data object Missing : LookupResult
}

fun findResult(posts: List<PostSummary>, id: Long): LookupResult {
    val post = posts.firstOrNull { it.id == id } ?: return LookupResult.Missing
    return LookupResult.Found(post)
}

fun describe(result: LookupResult): String = when (result) {
    // Found 타입인 분기에서만 post 프로퍼티를 읽을 수 있다.
    is LookupResult.Found -> "조회 성공: ${result.post.title}"
    LookupResult.Missing -> "조회 결과 없음"
}

fun main() {
    val posts = listOf(PostSummary(1L, "원두", "shop01"))
    println(describe(findResult(posts, 1L)))
    println(describe(findResult(posts, 99L)))
}