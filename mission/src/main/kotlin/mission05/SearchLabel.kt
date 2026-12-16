package mission05

fun cleanKeyword(raw: String?): String? =
    // null이면 ?. 뒤를 건너뛰고, 공백을 제거한 뒤 비었다면 takeIf가 null을 반환한다.
    raw?.trim()?.takeIf { it.isNotEmpty() }

fun searchLabel(raw: String?): String {
    // 정리한 검색어가 없으면 여기서 함수를 끝낸다.
    val keyword = cleanKeyword(raw) ?: return "검색어 없음"
    return "검색어: $keyword"
}

fun keywordLength(raw: String?): Int? =
    // 정리한 검색어가 null이면 let 블록을 실행하지 않고 null을 반환한다.
    cleanKeyword(raw)?.let { keyword -> keyword.length }

fun main() {
    val inputs = listOf(null, "   ", "  코틀린  ", "스프링 부트")
    inputs.forEach { raw ->
        println(searchLabel(raw))
    }
    inputs.forEach { raw ->
        println("글자 수=${keywordLength(raw)}")
    }
}