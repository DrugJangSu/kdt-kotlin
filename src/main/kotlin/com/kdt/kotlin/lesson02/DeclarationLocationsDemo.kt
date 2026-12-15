package com.kdt.kotlin.lesson02 // 이 파일이 속한 패키지

const val TOP_MAX_TITLE = 20 // 파일 최상위 상수. const는 컴파일할 때 값이 확정되는 상수(기본 타입, 문자열만 가능)

object SharedPostRules { // object: 프로그램 전체에서 딱 하나만 존재하는 객체(싱글톤)
    const val MAX_TITLE = 20 // object 안의 상수. SharedPostRules.MAX_TITLE 로 사용
}

class SamplePost { // 일반 클래스
    companion object { // 클래스에 딸린 공용 공간. 객체를 만들지 않고 클래스 이름으로 접근한다(Java의 static과 비슷)
        const val MAX_TITLE = 20 // SamplePost.MAX_TITLE 로 사용
    }
}

fun main() { // 프로그램 시작점
    println("파일 최상위: $TOP_MAX_TITLE") // 이름만으로 바로 접근
    println("object: ${SharedPostRules.MAX_TITLE}") // object 이름을 앞에 붙여 접근
    println("companion object: ${SamplePost.MAX_TITLE}") // 클래스 이름을 앞에 붙여 접근
}
