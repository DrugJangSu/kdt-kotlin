package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

import java.io.StringReader // 문자열을 파일처럼 읽어 주는 Java 클래스

class TrackedReader(text: String) : StringReader(text) { // StringReader를 상속해 닫혔는지 기록하는 클래스
    var closed: Boolean = false // 닫혔는지 저장하는 상태값
        private set // 값을 바꾸는 것은 이 클래스 안에서만 가능 (밖에서는 읽기만)

    override fun close() { // 부모의 close()를 덮어써서 기록 기능을 추가
        closed = true // 닫혔다고 표시
        super.close() // 원래의 닫기 동작도 그대로 실행
    }
}

fun readAndClose(reader: TrackedReader): String = // 읽고 나서 자동으로 닫는 함수
    // 읽은 문자열을 반환하고, 블록을 빠져나갈 때 reader를 닫는다.
    reader.use { it.readText() } // use: 블록이 끝나면 close()를 자동 호출 (Java의 try-with-resources와 비슷)

fun readThenFail(reader: TrackedReader): String = // 읽은 뒤 일부러 실패하는 함수
    reader.use { // 예외가 나도 use가 close()를 호출해 준다
        it.readText() // 내용을 끝까지 읽는다
        // 실패 경로에서도 close가 불리는지 확인할 수 있도록 예외를 발생시킨다.
        throw IllegalArgumentException("읽은 뒤 실패 재현") // 일부러 예외를 던진다
    }

fun main() { // 프로그램 시작점
    val normal = TrackedReader("참고글") // 정상 경로 확인용 reader
    println("읽은 값=${readAndClose(normal)}") // 읽은 내용 출력 -> 참고글
    println("정상 처리 후 닫힘=${normal.closed}") // use가 닫아 주었으므로 true

    val failed = TrackedReader("참고글") // 실패 경로 확인용 reader
    try { // 예외가 날 수 있는 코드를 감싼다
        readThenFail(failed) // 내부에서 예외가 발생한다
    } catch (ex: IllegalArgumentException) { // 던져진 예외를 여기서 잡는다
        println("처리 오류=${ex.message}") // 예외 메시지 출력 -> 읽은 뒤 실패 재현
    }
    println("예외 처리 후 닫힘=${failed.closed}") // 예외가 나도 닫혔으므로 true
}
