package lesson04

data class Book(
    val id: Long,
    val title: String,
    val author: String,
    val price: Int,
    val stock: Int,
)

fun main() {
    val books = listOf(
        Book(5L, "Kotlin 심화", "김개발", 40000, 2),
        Book(1L, "Kotlin 입문", "김개발", 30000, 0),
        Book(3L, "Kotlin 기초", "김개발", 25000, 4),
        Book(2L, "Spring 실전", "이자바", 35000, 3),
        Book(4L, "Java 기초", "김개발", 27000, 0),
        Book(6L, "Java 중급", "박스프", 32000, 5),
    )

    // 1) 품절 도서 목록 — stock == 0인 책을 제목 오름차순으로 연결
    val soldOutTitles = books
        .filter { it.stock == 0 }
        .sortedBy { it.title }
        .map { it.title }
        .joinToString(", ")
    println("품절 도서=$soldOutTitles")

    // 2) 저자별 책 수 — author 기준 그룹핑 후 건수 집계
    val countsByAuthor = books.groupingBy { it.author }.eachCount()
    println("저자별 책 수=$countsByAuthor")

    // 3) 없는 책 찾기 — id 100은 없으므로 null
    val missing = books.firstOrNull { it.id == 100L }
    println("id 100 책=$missing")

    // 4) 전체 재고 가치 — price * stock 합계
    val totalValue = books.sumOf { it.price * it.stock }
    println("총 재고 가치=$totalValue")

    // 5) 품절 도서 존재 여부
    val hasSoldOut = books.any { it.stock == 0 }
    println("품절 도서 있음=$hasSoldOut")

    // 6) 원본 순서 유지 확인
    println("처리 전 id=${books.map { it.id }}")
    println("처리 후 id=${books.map { it.id }}")
}