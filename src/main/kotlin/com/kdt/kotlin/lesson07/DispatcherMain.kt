package com.kdt.kotlin.lesson07

import java.nio.file.Files
import java.nio.file.Path
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main() = runBlocking {
    // CPU로 계산하는 블록을 Default에서 실행한 뒤 합계를 호출자에게 돌려준다.
    val total = withContext(Dispatchers.Default) {
        var sum = 0L
        for (number in 1..1_000) {
            sum += number
        }
        // 블록 마지막의 sum이 withContext의 반환값이다.
        sum
    }
    println("합계: $total")

    val title = withContext(Dispatchers.IO) {
        // 동기 파일 읽기를 I/O 작업용 실행 환경에서 수행한다.
        Files.readString(Path.of("sample-data", "reference-title.txt")).trim()
    }
    println("파일 제목: $title")
}