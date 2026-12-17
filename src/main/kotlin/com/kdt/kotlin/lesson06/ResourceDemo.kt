package com.kdt.kotlin.lesson06

import java.io.StringReader

class TrackedReader(text: String) : StringReader(text) {
    var closed: Boolean = false
        private set

    override fun close() {
        closed = true
        super.close()
    }
}

fun readAndClose(reader: TrackedReader): String =
    // 읽은 문자열을 반환하고, 블록을 빠져나갈 때 reader를 닫는다.
    reader.use { it.readText() }

fun readThenFail(reader: TrackedReader): String =
    reader.use {
        it.readText()
        // 실패 경로에서도 close가 불리는지 확인할 수 있도록 예외를 발생시킨다.
        throw IllegalArgumentException("읽은 뒤 실패 재현")
    }

fun main() {
    val normal = TrackedReader("참고글")
    println("읽은 값=${readAndClose(normal)}")
    println("정상 처리 후 닫힘=${normal.closed}")

    val failed = TrackedReader("참고글")
    try {
        readThenFail(failed)
    } catch (ex: IllegalArgumentException) {
        println("처리 오류=${ex.message}")
    }
    println("예외 처리 후 닫힘=${failed.closed}")
}