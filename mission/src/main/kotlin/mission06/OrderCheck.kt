// 이 파일이 속한 묶음(패키지) 이름을 정한다.
package mission06

// 문자열(String?)을 수량(Int)으로 바꾸는 함수. String?의 ?는 "null일 수도 있다"는 뜻이다.
fun parseQuantity(raw: String?): Int {
    // requireNotNull: 값이 null이면 IllegalArgumentException을 던지고, 아니면 null이 아닌 값으로 돌려준다.
    val text = requireNotNull(raw) { "수량 값이 없습니다." }
    // toIntOrNull(): 숫자로 바꿀 수 있으면 Int, 못 바꾸면 null을 돌려준다(예외를 던지지 않는다).
    val quantity = requireNotNull(text.toIntOrNull()) { "수량은 정수여야 합니다." }
    // require: 조건이 거짓이면 IllegalArgumentException을 던진다. 여기서는 1 이상인지 확인한다.
    require(quantity >= 1) { "수량은 1 이상이어야 합니다." }
    // 모든 검사를 통과했으니 수량을 돌려준다.
    return quantity
}

// 재고 목록(Map)에서 상품 ID로 재고 수량을 찾는 함수. = 뒤의 식이 곧 반환값이다.
fun findStock(stocks: Map<String, Int>, productId: String): Int =
    // stocks[productId]는 없으면 null. checkNotNull은 null이면 IllegalStateException을 던진다.
    checkNotNull(stocks[productId]) { "재고 정보가 없습니다: $productId" }

// 주문 가능 여부를 문장으로 만들어 돌려주는 함수.
fun orderMessage(stocks: Map<String, Int>, productId: String, rawQuantity: String?): String =
    // try: 예외가 날 수 있는 코드를 감싸는 블록. try도 값을 돌려주는 식으로 쓸 수 있다.
    try {
        // 수량 문자열을 검사하며 Int로 변환한다. 실패하면 아래 catch로 넘어간다.
        val quantity = parseQuantity(rawQuantity)
        // 해당 상품의 재고를 찾는다. 없으면 예외가 발생한다.
        val stock = findStock(stocks, productId)
        // check: 조건이 거짓이면 IllegalStateException을 던진다. 재고가 충분한지 확인한다.
        check(stock >= quantity) { "재고가 부족합니다. 요청=$quantity, 재고=$stock" }
        // 예외가 없었다면 try 블록의 마지막 값(이 문자열)이 결과가 된다. ${}로 변수를 문자열에 넣는다.
        "주문 가능: $productId ${quantity}개"
    // IllegalArgumentException(잘못된 입력 값)이 발생하면 이 블록이 실행된다.
    } catch (ex: IllegalArgumentException) {
        // ex.message에는 위에서 적어둔 오류 메시지가 들어 있다.
        "입력 오류=${ex.message}"
    // IllegalStateException(상태가 맞지 않음: 재고 없음/부족)이 발생하면 실행된다.
    } catch (ex: IllegalStateException) {
        "상태 오류=${ex.message}"
    // finally: 성공하든 실패하든 항상 마지막에 실행된다.
    } finally {
        // 정리 작업을 흉내 내는 출력. 결과 메시지보다 먼저 찍히는 점에 주목하자.
        println("주문 검사 종료")
    }

// Result<Int>(성공 또는 실패를 담은 상자)를 사람이 읽을 문장으로 바꾸는 함수.
fun describeParsed(result: Result<Int>): String =
    // fold: 성공이면 onSuccess, 실패면 onFailure 쪽을 실행해 하나의 값으로 만든다.
    result.fold(
        // 성공했을 때: 상자 안의 수량을 꺼내 문장으로 만든다.
        onSuccess = { quantity -> "수량=$quantity" },
        // 실패했을 때: 예외 객체에서 이유(메시지)를 꺼낸다.
        onFailure = { ex -> "실패 이유=${ex.message}" },
    )

// 프로그램이 시작되는 곳.
fun main() {
    // 재고 목록: "coffee"라는 상품이 5개 있다. mapOf는 읽기 전용 Map을 만든다.
    val stocks = mapOf("coffee" to 5)

    // (상품 ID, 수량 문자열) 쌍 여섯 개로 테스트 목록을 만든다.
    listOf(
        // 정상: 2개 주문 → 주문 가능
        "coffee" to "2",
        // 수량이 null → "수량 값이 없습니다."
        "coffee" to null,
        // 숫자가 아님 → "수량은 정수여야 합니다."
        "coffee" to "abc",
        // 0은 1 미만 → "수량은 1 이상이어야 합니다."
        "coffee" to "0",
        // 재고(5)보다 많음 → "재고가 부족합니다."
        "coffee" to "9",
        // 재고 목록에 없는 상품 → "재고 정보가 없습니다."
        "juice" to "1",
    // forEach: 목록의 각 쌍을 하나씩 꺼내 실행한다. (productId, rawQuantity)로 쌍을 풀어서 받는다.
    ).forEach { (productId, rawQuantity) ->
        // 주문 결과 문장을 화면에 출력한다.
        println(orderMessage(stocks, productId, rawQuantity))
    }

    // runCatching: 블록 안에서 예외가 나도 프로그램이 멈추지 않고 Result(실패)로 담아준다. "x"는 실패한다.
    println(describeParsed(runCatching { parseQuantity("x") }))
    // "3"은 성공해서 "수량=3"이 출력된다.
    println(describeParsed(runCatching { parseQuantity("3") }))
}
