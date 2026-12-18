package mission07

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class IdolLineupTest {

    @Test
    fun sequentialWaitsForBoth() = runTest {
        val start = currentTime
        assertEquals(DebutLineup("하늘", "민재"), loadLineupSequential())
        // 300ms 뒤에 500ms를 이어서 기다린다.
        assertEquals(800L, currentTime - start)
    }

    @Test
    fun concurrentOverlapsTheWaits() = runTest {
        val start = currentTime
        assertEquals(DebutLineup("하늘", "민재"), loadLineupConcurrent())
        // 두 조회가 겹쳐서 더 긴 500ms만 걸린다.
        assertEquals(500L, currentTime - start)
    }

    @Test
    fun fanPickNeedsTheIdFirst() = runTest {
        val start = currentTime
        assertEquals("유나", loadFanPick())
        // 번호 조회 200ms 뒤에 유나 조회 800ms를 이어서 기다린다.
        assertEquals(1_000L, currentTime - start)
    }

    @Test
    fun unknownMemberFailsWithoutWaiting() = runTest {
        val start = currentTime
        var error: IllegalArgumentException? = null
        try {
            fetchMember(4)
        } catch (ex: IllegalArgumentException) {
            // 예외가 나면 여기서 받아 둔다.
            error = ex
        }
        // 예외가 났어야 null이 아니다.
        assertNotNull(error)
        // require가 delay보다 먼저라서 시간이 흐르지 않는다.
        assertEquals(0L, currentTime - start)
    }
}