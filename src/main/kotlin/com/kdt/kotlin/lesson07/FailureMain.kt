package com.kdt.kotlin.lesson07

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun loadRequiredTitles(): ReferenceTitles = coroutineScope {
    // 첫 조회는 결과 대신 예외가 발생하는 상황을 재현한다.
    val first = async<String> {
        delay(100L)
        throw IllegalStateException("첫 번째 참고글 조회 실패")
    }
    // 같은 범위의 자식이므로 첫 조회에서 오류가 발생하면 이 작업도 취소된다.
    val second = async {
        try {
            fetchTitle(2)
        } catch (ex: CancellationException) {
            println("두 번째 작업 취소")
            throw ex // 취소를 정상 결과로 바꾸지 않고 전달한다.
        } finally {
            println("두 번째 작업 정리")
        }
    }
    ReferenceTitles(first.await(), second.await())
}

fun main() = runBlocking {
    try {
        // 자식 작업의 정리가 끝난 뒤 도착한 예외를 범위 바깥의 catch에서 받는다.
        loadRequiredTitles()
    } catch (ex: CancellationException) {
        throw ex
    } catch (ex: IllegalStateException) {
        println("오류 처리: ${ex.message}")
    }
    println("호출자에서 다음 작업 진행")
}