package com.kdt.kotlin.lesson05

fun cleanWithIf(raw: String?): String? {
    val found = raw ?: return null
    // 앞뒤 공백을 제거한 새 문자열을 만든 뒤 비었는지 확인한다.
    val trimmed = found.trim()
    if (trimmed.isEmpty()) {
        return null
    }
    return trimmed
}

fun cleanOptional(raw: String?): String? =
    // null이면 뒤를 건너뛰고, 값이 있어도 정리 뒤 비었다면 null을 반환한다.
    raw?.trim()?.takeIf { it.isNotEmpty() }

fun main() {
    val inputs = listOf(null, "", "   ", "  shop01  ")
    inputs.forEach { raw ->
        println("입력=[$raw], 단계형=${cleanWithIf(raw)}, 연결형=${cleanOptional(raw)}")
    }
    val original = "  shop01  "
    cleanOptional(original)
    println("원본 유지=[$original]")
    println("takeUnless 공백=${"   ".takeUnless { it.isBlank() }}")
}