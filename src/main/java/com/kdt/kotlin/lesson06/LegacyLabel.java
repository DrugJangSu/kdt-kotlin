package com.kdt.kotlin.lesson06; // 이 파일이 속한 패키지

public class LegacyLabel { // 기존 Java로 만들어진 클래스라고 가정한 예제
    private final String text; // private final: 클래스 밖에서 못 보고, 한 번 정하면 바꿀 수 없는 필드

    public LegacyLabel(String text) { // 생성자: 객체를 만들 때 text 값을 받는다
        // Java에서는 별도 null 검사 없이 null도 보관할 수 있다.
        this.text = text; // this.text는 필드, text는 전달받은 값
    }

    public String getText() { // 필드 값을 읽어 가는 getter 메서드
        // Kotlin에서는 이 getter를 legacy.text로 읽을 수 있다.
        return text; // 보관 중인 값을 그대로 반환 (null일 수 있음)
    }

    // 객체를 만들지 않고 클래스 이름으로 호출하는 Java 메서드다.
    public static String prefix() { // static 메서드
        return "Java"; // 고정 문자열 반환
    }
}
