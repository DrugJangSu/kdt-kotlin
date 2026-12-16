package com.kdt.kotlin.lesson06; // 이 파일이 속한 패키지

// Kotlin이 만든 타입을 실제 Java 소스에서 호출한다.
public class BridgeCaller { // Kotlin 코드를 호출해 보는 Java 클래스
    public static String readPlain() { // static: 객체를 만들지 않고 클래스 이름으로 호출 가능
        // 일반 data class의 companion 함수와 getter를 호출한다.
        return PlainSummary.Companion.of("원두").getTitle(); // Java에서는 Companion을 거쳐 호출하고, 값은 getTitle()로 읽는다
    }

    public static String read() { // @JvmRecord/@JvmStatic을 쓴 타입을 호출하는 메서드
        // 정적 생성 함수와 JVM record의 접근자를 호출한다.
        return BridgeSummary.of("커피").title(); // Companion 없이 바로 호출하고, 값은 title()로 읽는다
    }

    public static String defaultGreeting() { // 기본 인자를 생략하고 호출하는 예시
        return new GreetingComposer().message("shop01"); // @JvmOverloads 덕분에 prefix 없이 message(name)만 호출 가능
    }
}
