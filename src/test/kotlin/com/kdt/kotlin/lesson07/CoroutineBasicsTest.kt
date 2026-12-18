// 이 파일이 속한 폴더(패키지) 이름. 같은 패키지라서 loadSequential 등을 import 없이 바로 쓸 수 있다.
package com.kdt.kotlin.lesson07

import kotlinx.coroutines.ExperimentalCoroutinesApi        // "아직 실험적인 기능"이라는 표시. 아래 @OptIn과 짝이다
import kotlinx.coroutines.test.currentTime                 // 테스트용 "가상 시계"의 현재 시각(ms)
import kotlinx.coroutines.test.runTest                     // 코루틴 테스트를 실행하는 함수
import org.junit.jupiter.api.Assertions.assertEquals       // "기대값 == 실제값"인지 검사
import org.junit.jupiter.api.Assertions.assertNull         // 값이 null인지 검사
import org.junit.jupiter.api.Test                          // 이 함수가 테스트라는 표시

// currentTime이 실험적 기능이라 "알고 쓰겠다"고 허락해 주는 표시. 없으면 경고/에러가 난다.
@OptIn(ExperimentalCoroutinesApi::class)
class CoroutineBasicsTest {
    // @Test가 붙은 함수는 테스트 실행 시 자동으로 하나씩 실행된다.
    // runTest { }는 코루틴 안에서 테스트를 돌리고, delay를 "진짜로 기다리지 않고" 가상 시간으로 건너뛴다.
    // 그래서 1초짜리 대기도 테스트는 눈 깜짝할 사이에 끝난다.
    @Test
    fun sequentialWaitsForBothInOrder() = runTest {
        val start = currentTime // 시작 시점의 가상 시각을 기록해 둔다.
        // assertEquals(기대값, 실제값): 둘이 다르면 테스트가 실패한다.
        // data class는 내용이 같으면 같은 것으로 취급(equals 자동 생성)하므로 이렇게 비교할 수 있다.
        assertEquals(ReferenceTitles("참고글 1", "참고글 2"), loadSequential())
        // 두 delay가 차례로 실행되므로 가상 시간의 증가량은 400 + 600ms다.
        // 1_000L의 _는 자릿수 구분용이라 1000과 같다. (끝 시각 - 시작 시각 = 걸린 시간)
        assertEquals(1_000L, currentTime - start)
    }

    @Test
    fun concurrentOverlapsTheWaits() = runTest {
        val start = currentTime
        assertEquals(ReferenceTitles("참고글 1", "참고글 2"), loadConcurrent())
        // 동시 실행의 증가량은 더 오래 기다리는 작업의 600ms다.
        // (400ms 작업은 600ms 작업이 기다리는 동안 함께 끝난다.)
        assertEquals(600L, currentTime - start)
    }

    @Test
    fun listKeepsInputOrder() = runTest {
        val start = currentTime
        // 완료 시각 순서와 상관없이 결과 목록은 입력 순서를 따라야 한다.
        // 2번(600ms)보다 1번(400ms)이 먼저 끝나지만 결과는 [2, 1] 순서 그대로다.
        assertEquals(listOf("참고글 2", "참고글 1"), loadMany(listOf(2, 1)))
        // 전부 동시에 시작했으므로 가장 긴 작업인 600ms만 걸린다.
        assertEquals(600L, currentTime - start)
    }

    @Test
    fun timeoutReturnsNullAtTheLimit() = runTest {
        val start = currentTime
        // 600ms 조회가 300ms 안에 끝나지 않아 정상 결과를 받지 못한다.
        // 시간 초과면 withTimeoutOrNull이 null을 돌려주므로 assertNull로 검사한다.
        assertNull(loadTitleWithin(300L))
        // 600ms를 다 기다리지 않고 제한 시간인 300ms 시점에서 취소된다.
        assertEquals(300L, currentTime - start)
    }

    @Test
    fun enoughTimeReturnsTheTitle() = runTest {
        val start = currentTime
        // 700ms가 지나기 전에 조회가 끝나므로 제목을 받는다.
        assertEquals("참고글 2", loadTitleWithin(700L))
        // 제한(700ms)이 아니라 실제 작업 시간인 600ms만 지난다.
        assertEquals(600L, currentTime - start)
    }
}
