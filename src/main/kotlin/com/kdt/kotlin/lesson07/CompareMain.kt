// 이 파일이 속한 폴더(패키지) 이름. 같은 패키지라서 ReferenceExamples.kt의 함수를 import 없이 바로 쓸 수 있다.
package com.kdt.kotlin.lesson07

import kotlinx.coroutines.runBlocking     // 일반 main에서 코루틴(suspend 함수)을 부르기 위한 입구
import kotlin.time.measureTimedValue      // 코드 블록의 "결과값 + 걸린 시간"을 함께 재 주는 함수

// runBlocking: 안의 작업이 전부 끝날 때까지 main을 붙잡아 둔다.
// loadSequential 같은 suspend 함수는 코루틴 안에서만 부를 수 있어서 필요하다.
fun main() = runBlocking {
    // 반환값과 경과 시간을 한 번의 실행으로 함께 기록한다.
    // measureTimedValue { ... }는 블록을 실행한 뒤 TimedValue를 돌려준다.
    //   .value    → 블록이 돌려준 결과 (여기서는 ReferenceTitles)
    //   .duration → 걸린 시간
    val sequential = measureTimedValue { loadSequential() }
    println("순차 결과: ${sequential.value}")                         // ${ }는 문자열 안에 값을 끼워 넣는 문법
    println("순차 시간: ${sequential.duration.inWholeMilliseconds}ms") // 걸린 시간을 밀리초(1/1000초) 정수로 출력. 약 1000ms 예상

    // 같은 입력의 대기를 겹친 경우를 따로 재고 두 결과를 비교한다.
    val concurrent = measureTimedValue { loadConcurrent() }
    println("동시 결과: ${concurrent.value}")
    println("동시 시간: ${concurrent.duration.inWholeMilliseconds}ms") // 두 작업이 겹쳐서 약 600ms 예상

    // 1번이 먼저 끝나도 결과 목록은 입력한 2, 1 순서를 유지한다.
    // listOf(2, 1)은 [2, 1] 목록을 만든다. 1번(0.4초)이 2번(0.6초)보다 먼저 끝나지만
    // awaitAll은 끝난 순서가 아니라 넣은 순서대로 돌려주므로 ["참고글 2", "참고글 1"]이 나온다.
    println("목록 결과: ${loadMany(listOf(2, 1))}")
}
