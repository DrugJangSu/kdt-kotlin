package lesson05

class Coupon {
    var name: String = ""
    var discountPercent: Int = 0
}

fun createCoupon(name: String, discountPercent: Int): Coupon =
    Coupon().apply {
        // 왼쪽은 새 Coupon의 프로퍼티, 오른쪽은 함수가 받은 인자다.
        this.name = name
        this.discountPercent = discountPercent
    }

fun finalPrice(coupon: Coupon, price: Int): Int =
// run 안에서 discountPercent는 coupon의 프로퍼티, price는 함수가 받은 인자다.
    // 마지막 식의 계산 결과가 run의 반환값이 된다.
    coupon.run { price - price * discountPercent / 100 }

fun main() {
    // also는 값을 확인하고 같은 객체를 반환하므로 coupon에는 Coupon이 담긴다.
    val coupon: Coupon = createCoupon("신규 가입", 10).also {
        println("쿠폰 생성=${it.name}")
    }

    // let은 마지막 식(문자열)을 반환한다.
    val message: String = coupon.let { "${it.name} ${it.discountPercent}% 할인" }
    println(message)

    // 20000 - 20000 * 10 / 100 = 20000 - 2000 = 18000
    val discounted: Int = finalPrice(coupon, 20000)
    println("할인 적용가=$discounted")
}