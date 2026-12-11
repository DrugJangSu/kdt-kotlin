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