// 이 파일이 속한 폴더(패키지) 이름. 같은 패키지라서 ReferenceExamples.kt의 fetchTitle을 import 없이 쓸 수 있다.
package com.kdt.kotlin.lesson07

import kotlinx.coroutines.CancellationException // "작업이 취소됐다"는 것을 알리는 특별한 예외
import kotlinx.coroutines.runBlocking           // 일반 main에서 코루틴 세계로 들어가는 입구
import kotlinx.coroutines.withTimeoutOrNull     // 제한 시간 안에 못 끝나면 취소하고 null을 돌려주는 함수

// 조회 결과를 Result<String>에 담아 돌려주는 함수.
// Result는 "성공(값)" 또는 "실패(예외)" 중 하나를 담는 상자다. 예외를 던지는 대신 값으로 다룰 수 있다.
// "= try { ... } catch ..."는 try 식 전체가 함수의 반환값이라는 뜻이다.
suspend fun fetchTitleAsResult(id: Int): Result<String> =
    try {
        Result.success(fetchTitle(id)) // 성공하면 제목을 성공 상자에 담는다.
    } catch (ex: CancellationException) {
        throw ex // 취소 뒤의 코드를 계속 실행하지 않도록 호출자에게 전달한다.
    } catch (ex: IllegalArgumentException) {
        // 잘못된 번호의 입력 오류만 호출자가 읽을 수 있는 실패 값으로 돌려준다.
        // (fetchTitle의 require가 번호가 1, 2가 아니면 IllegalArgumentException을 던진다.)
        Result.failure(ex) // 예외를 던지지 않고 실패 상자에 담아 돌려준다.
    }

fun main() = runBlocking {
    // 1번은 올바른 번호라서 성공 상자가 돌아온다.
    val success = fetchTitleAsResult(1)
    // getOrNull(): 성공이면 값을, 실패면 null을 꺼낸다. → "성공 결과=참고글 1"
    println("성공 결과=${success.getOrNull()}")

    // 99는 잘못된 번호라서 실패 상자가 돌아온다. 프로그램이 죽지 않는다.
    val invalid = fetchTitleAsResult(99)
    // exceptionOrNull(): 실패면 예외를, 성공이면 null을 꺼낸다.
    // ?. 는 안전 호출로, 왼쪽이 null이면 .message를 부르지 않고 그냥 null로 둔다.
    println("실패 결과=${invalid.exceptionOrNull()?.message}")

    var continued = false // 취소된 뒤에 코드가 계속 실행되는지 확인하기 위한 깃발. 처음엔 false다.
    // 제한 시간은 100ms인데 2번 조회는 600ms가 걸리므로 시간 초과로 취소된다.
    val limited = withTimeoutOrNull(100L) {
        fetchTitleAsResult(2)
        // 조회가 시간 초과로 취소되면 이 줄까지 실행되지 않아 false가 유지된다.
        // (위 함수가 CancellationException을 다시 던지기 때문에 여기까지 오지 못한다.)
        continued = true
        "조회 이후 코드"
    }
    println("시간 제한 결과=$limited")        // 시간 초과로 null이 출력된다.
    println("취소 뒤 코드 실행=$continued")   // false가 출력된다.
}
