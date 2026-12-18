// 이 파일이 속한 폴더(패키지) 이름. 주소 같은 역할이다.
package com.kdt.kotlin.lesson07

import java.nio.file.Files                    // 파일을 읽고 쓰는 자바 도구
import java.nio.file.Path                     // 파일 경로를 표현하는 자바 도구
import kotlinx.coroutines.Dispatchers         // "어떤 스레드(일꾼)에서 실행할지" 고르는 선택지 모음
import kotlinx.coroutines.runBlocking         // 일반 main에서 코루틴 세계로 들어가는 입구
import kotlinx.coroutines.withContext         // 실행 환경(Dispatcher)을 바꿔서 블록을 실행하고 결과를 돌려주는 함수

// Dispatcher는 코루틴을 어떤 스레드에서 돌릴지 정하는 역할이다.
//   Dispatchers.Default → 계산 위주(CPU) 작업용
//   Dispatchers.IO      → 파일/네트워크처럼 기다림이 많은 작업용
fun main() = runBlocking {
    // CPU로 계산하는 블록을 Default에서 실행한 뒤 합계를 호출자에게 돌려준다.
    val total = withContext(Dispatchers.Default) {
        var sum = 0L // 합계를 담을 변수. var는 값을 바꿀 수 있는 변수다. (L은 Long 타입 표시)
        for (number in 1..1_000) { // 1부터 1000까지 반복한다. (1_000의 _는 자릿수 구분용이라 1000과 같다)
            sum += number // sum = sum + number 와 같다. 하나씩 더해 나간다.
        }
        // 블록 마지막의 sum이 withContext의 반환값이다.
        sum
    }
    println("합계: $total") // 1부터 1000까지의 합이므로 500500이 출력된다.

    val title = withContext(Dispatchers.IO) {
        // 동기 파일 읽기를 I/O 작업용 실행 환경에서 수행한다.
        // 동기 = 읽는 동안 그 스레드가 멈춰 기다린다는 뜻이다. 그래서 main 스레드 대신 IO 스레드에 맡긴다.
        // Path.of("sample-data", "reference-title.txt")는 sample-data/reference-title.txt 경로를 만든다.
        // 프로그램을 실행하는 위치(프로젝트 폴더) 기준이며, 파일이 없으면 에러가 난다.
        // Files.readString은 파일 전체를 문자열로 읽고, trim()은 앞뒤 공백과 줄바꿈을 지운다.
        Files.readString(Path.of("sample-data", "reference-title.txt")).trim()
    }
    println("파일 제목: $title") // 읽어 온 파일 내용을 출력한다.
}
