package com.kdt.kotlin.lesson02

const val TOP_MAX_TITLE = 20

object SharedPostRules {
    const val MAX_TITLE = 20
}

class SamplePost{
    companion object {
        const val MAX_TITLE = 20
    }
}

object PostRules {
    const val MAX_TITLE = 20
}

class DraftPost(title: String, val body: String) {
    val title: String = title;

    init {
        validateTitle(this.title)
    }
    private fun validateTitle(value: String) {
        require(value.isNotBlank()) {"제목을 입력해 주세요."}
        require(value.length <= PostRules.MAX_TITLE) {"제목은 20자 이내로 입력해주세요."}
    }
}

fun main() {
    println("파일 최상위=$TOP_MAX_TITLE")
    println("object=${SharedPostRules.MAX_TITLE}")
    println("companion object: ${SamplePost.MAX_TITLE}")
}

/*
class SamplePost {
    public static final int MAX_TITLE = 20;
    public static final Companion companion = new Companion();
}

 */