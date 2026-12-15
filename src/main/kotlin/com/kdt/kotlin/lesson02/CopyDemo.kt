package com.kdt.kotlin.lesson02 // 이 파일이 속한 패키지

class AuthorName(var nickname: String) // 작성자 이름 클래스. var라서 닉네임을 나중에 바꿀 수 있다

data class PostCard(val title: String, val author: AuthorName) // data class: 값 비교, copy(), 출력 등을 자동으로 만들어 주는 데이터용 클래스

fun main() { // 프로그램 시작점
    val original = PostCard("원두 소개", AuthorName("판매자")) // 원본 카드 생성
    // author를 새로 전달하지 않았으므로 두 카드가 같은 작성자 객체를 읽는다.
    val copied = original.copy(title = "드립 커피") // copy: 제목만 바꾸고 나머지는 그대로 복사한 새 카드(얕은 복사)

    // 같은 작성자 객체의 nickname을 바꾸므로 원본 카드에서도 바뀐 값을 읽는다.
    copied.author.nickname = "변경된 판매자" // 복사본의 작성자 닉네임 변경 (실은 같은 객체)
    println("원본 작성자: ${original.author.nickname}") // 원본도 "변경된 판매자"로 보인다
    println("작성자 객체 공유: ${original.author === copied.author}") // ===는 "완전히 같은 객체인가?" 비교 -> true

    // 수정 가능한 작성자 객체도 새로 만들면 서로 다른 객체를 사용한다.
    val separated = original.copy(author = AuthorName(original.author.nickname)) // 작성자를 새로 만들어 넘겨서 완전히 분리한다(깊은 복사 흉내)
    separated.author.nickname = "별도 작성자" // 분리된 쪽만 바뀐다
    println("원본 작성자 유지: ${original.author.nickname}") // 원본은 영향 없음
    println("별도 복사본 작성자: ${separated.author.nickname}") // "별도 작성자"
}
