package com.kdt.kotlin.lesson06 // 이 파일이 속한 패키지

fun parsePage(raw: String?): Int { // 문자열로 받은 페이지 번호를 검사해 Int로 바꾸는 함수
    // 요청 값이 없는 경우를 문자열 형식이나 범위 오류보다 먼저 처리한다.
    val text = requireNotNull(raw) { "page 값이 없습니다." } // raw가 null이면 IllegalArgumentException을 던지고, 아니면 null이 아닌 String으로 돌려준다
    val page = text.toIntOrNull() ?: throw IllegalArgumentException("page는 정수여야 합니다.") // 숫자로 못 바꾸면 null이 되어 ?: 오른쪽의 예외를 던진다
    // 문자열을 Int로 읽었더라도 음수이면 이 실습의 페이지 조건을 위반한다.
    require(page >= 0) { "page는 0 이상이어야 합니다." } // 조건이 거짓이면 IllegalArgumentException (잘못된 입력값에 사용)
    return page // 모든 검사를 통과한 페이지 번호 반환
}

fun pageMessage(raw: String?): String = // 검사 결과를 화면에 보여줄 문자열로 바꾸는 함수
    try { // try도 식이라서 마지막 값이 함수의 반환값이 된다
        "조회할 페이지=${parsePage(raw)}" // 성공하면 이 문자열이 반환된다
    } catch (ex: IllegalArgumentException) { // 입력값이 잘못되어 던져진 예외를 여기서 잡는다
        "입력 오류=${ex.message}" // 예외에 담긴 메시지를 문구로 만들어 반환
    } finally { // 성공이든 실패든 마지막에 항상 실행되는 부분
        println("페이지 검사 종료") // 결과와 상관없이 매번 출력된다
    }

fun requireSavedId(id: Long?): Long = // 저장 뒤 받은 id를 확인하는 함수
    // 저장이 끝난 뒤 존재해야 할 id가 없으면 코드 내부의 상태 오류로 알린다.
    checkNotNull(id) { "저장 후 id가 없습니다." } // null이면 IllegalStateException (프로그램 상태가 잘못됐을 때 사용)

fun main() { // 프로그램 시작점
    listOf("2", null, "x", "-1").forEach { raw -> println(pageMessage(raw)) } // 정상, null, 숫자 아님, 음수 4가지 입력을 차례로 확인

    try { // 예외가 날 수 있는 코드를 감싼다
        requireSavedId(null) // null을 넘겼으므로 IllegalStateException 발생
    } catch (ex: IllegalStateException) { // 상태 오류 예외를 여기서 처리
        println("상태 오류=${ex.message}") // 예외 메시지 출력 -> 저장 후 id가 없습니다.
    }

    // 이 예제에서는 실패를 값으로 받아 성공과 실패 문구를 따로 만든다.
    val result: Result<Int> = runCatching { parsePage("x") } // runCatching: 예외가 나도 던지지 않고 성공/실패를 Result 객체에 담는다
    println("실패인가=${result.isFailure}") // "x"는 정수가 아니라서 실패 -> true
    println("값만 읽은 결과=${result.getOrNull()}") // 성공 값을 꺼내고, 실패면 null -> null
    println("실패 이유=${result.exceptionOrNull()?.message}") // 실패했을 때의 예외 메시지 -> page는 정수여야 합니다.
    // 성공 값과 실패 예외를 각각 받아 모두 화면에 표시할 문자열로 바꾼다.
    val notice = result.fold( // fold: 성공이면 첫 번째 람다, 실패면 두 번째 람다를 실행
        onSuccess = { page -> "페이지=$page" }, // 성공일 때 값(page)으로 문구 생성
        onFailure = { ex -> "입력 확인: ${ex.message}" }, // 실패일 때 예외(ex)로 문구 생성
    )
    println(notice) // 실패 경우이므로 "입력 확인: page는 정수여야 합니다." 출력
}
