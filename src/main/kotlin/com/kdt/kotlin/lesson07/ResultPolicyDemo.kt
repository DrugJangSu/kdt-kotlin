package com.kdt.kotlin.lesson07

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeoutOrNull

suspend fun fetchTitleAsResult(id: Int): Result<String> =
    try {
        Result.success(fetchTitle(id))
    } catch (ex: CancellationException) {
        throw ex // 취소 뒤의 코드를 계속 실행하지 않도록 호출자에게 전달한다.
    } catch (ex: IllegalArgumentException) {
        // 잘못된 번호의 입력 오류만 호출자가 읽을 수 있는 실패 값으로 돌려준다.
        Result.failure(ex)
    }

fun main() = runBlocking {
    val success = fetchTitleAsResult(1)
    println("성공 결과=${success.getOrNull()}")

    val invalid = fetchTitleAsResult(99)
    println("실패 결과=${invalid.exceptionOrNull()?.message}")

    var continued = false
    val limited = withTimeoutOrNull(100L) {
        fetchTitleAsResult(2)
        // 조회가 시간 초과로 취소되면 이 줄까지 실행되지 않아 false가 유지된다.
        continued = true
        "조회 이후 코드"
    }
    println("시간 제한 결과=$limited")
    println("취소 뒤 코드 실행=$continued")
}