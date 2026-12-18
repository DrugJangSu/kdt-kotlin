package com.kdt.kotlin.lesson07

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CoroutineBasicsTest {
    @Test
    fun sequentialWaitsForBothInOrder() = runTest {
        val start = currentTime
        assertEquals(ReferenceTitles("참고글 1", "참고글 2"), loadSequential())
        // 두 delay가 차례로 실행되므로 가상 시간의 증가량은 400 + 600ms다.
        assertEquals(1_000L, currentTime - start)
    }

    @Test
    fun concurrentOverlapsTheWaits() = runTest {
        val start = currentTime
        assertEquals(ReferenceTitles("참고글 1", "참고글 2"), loadConcurrent())
        // 동시 실행의 증가량은 더 오래 기다리는 작업의 600ms다.
        assertEquals(600L, currentTime - start)
    }

    @Test
    fun listKeepsInputOrder() = runTest {
        val start = currentTime
        // 완료 시각 순서와 상관없이 결과 목록은 입력 순서를 따라야 한다.
        assertEquals(listOf("참고글 2", "참고글 1"), loadMany(listOf(2, 1)))
        assertEquals(600L, currentTime - start)
    }

    @Test
    fun timeoutReturnsNullAtTheLimit() = runTest {
        val start = currentTime
        // 600ms 조회가 300ms 안에 끝나지 않아 정상 결과를 받지 못한다.
        assertNull(loadTitleWithin(300L))
        assertEquals(300L, currentTime - start)
    }

    @Test
    fun enoughTimeReturnsTheTitle() = runTest {
        val start = currentTime
        // 700ms가 지나기 전에 조회가 끝나므로 제목을 받는다.
        assertEquals("참고글 2", loadTitleWithin(700L))
        assertEquals(600L, currentTime - start)
    }
}