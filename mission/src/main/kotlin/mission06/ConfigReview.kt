// 이 파일이 속한 묶음(패키지) 이름.
package mission06

// 자바의 StringReader(문자열을 파일처럼 읽는 도구)를 가져다 쓰겠다는 선언.
import java.io.StringReader

// StringReader를 물려받아(:) "닫혔는지 기록"하는 기능을 더한 클래스. text는 읽을 문자열이다.
class RecordingReader(text: String) : StringReader(text) {
    // 닫혔는지 저장하는 변수. 처음엔 false(안 닫힘).
    var closed: Boolean = false
        // 값을 바꾸는 건 이 클래스 안에서만 가능하게 막는다. 밖에서는 읽기만 된다.
        private set

    // 부모의 close()를 덮어써서(override) 우리만의 동작을 추가한다.
    override fun close() {
        // 닫혔다고 기록한다.
        closed = true
        // 원래(부모)의 close() 동작도 그대로 실행한다.
        super.close()
    }
}

// sealed interface: 허용된 구현체가 이 파일 안으로 한정된 "결과 종류 모음". when에서 빠짐없이 검사하기 좋다.
sealed interface ConfigResult {
    // 설정을 잘 읽은 경우. data class는 값을 담는 용도로, 출력/비교 기능이 자동으로 생긴다.
    data class Loaded(val value: String) : ConfigResult
    // 내용이 비어 있는 경우. 담을 값이 없어서 data object(단 하나뿐인 객체)로 만들었다.
    data object Empty : ConfigResult
    // 형식이 틀린 경우. 문제가 된 원문을 line에 담는다.
    data class Invalid(val line: String) : ConfigResult
}

// reader에서 내용을 읽어 어떤 결과인지 판단하는 함수.
fun loadConfig(reader: RecordingReader): ConfigResult {
    // use: 블록이 끝나면(오류가 나도) 자동으로 close()를 불러준다. 전체 내용을 문자열로 읽는다.
    val text = reader.use { it.readText() }
    // when: 위에서부터 조건을 차례로 검사해 처음 맞는 것의 값을 돌려준다.
    return when {
        // 비었거나 공백뿐이면 Empty
        text.isBlank() -> ConfigResult.Empty
        // "title="로 시작하면 그 앞부분을 떼어낸 나머지를 값으로 담아 Loaded
        text.startsWith("title=") -> ConfigResult.Loaded(text.removePrefix("title="))
        // 위 둘 다 아니면 형식 오류
        else -> ConfigResult.Invalid(text)
    }
}

// 결과 종류에 따라 출력할 문장을 만드는 함수. when이 곧 반환값이다.
fun configMessage(result: ConfigResult): String = when (result) {
    // is: 결과가 Loaded 타입인지 확인. 맞으면 result.value를 바로 쓸 수 있다.
    is ConfigResult.Loaded -> "제목: ${result.value}"
    // Empty는 객체가 하나뿐이라 is 없이 비교한다.
    ConfigResult.Empty -> "설정 없음"
    // sealed라서 세 경우를 다 적으면 else가 필요 없다.
    is ConfigResult.Invalid -> "형식 오류: ${result.line}"
}

// 읽은 뒤 일부러 실패시키는 함수. 실패해도 reader가 닫히는지 보여주기 위한 예제다.
fun failAfterRead(reader: RecordingReader): String =
    // use 블록: 안에서 예외가 터져도 reader는 반드시 닫힌다.
    reader.use {
        // 내용을 읽는다(결과는 쓰지 않는다).
        it.readText()
        // error(): IllegalStateException을 던진다. 그래서 이 함수는 값을 돌려주지 못한다.
        error("읽은 뒤 실패")
    }

// 설정 담당자 정보를 다루는 클래스.
class ConfigSession {
    // lateinit: "나중에 값을 넣을 테니 지금은 비워두겠다"는 표시. 값을 넣기 전에 읽으면 오류가 난다.
    lateinit var owner: String

    // by lazy: 처음 사용할 때 딱 한 번만 계산하고, 그 결과를 계속 재사용한다.
    val banner: String by lazy {
        // 계산이 실제로 일어나는 시점을 눈으로 확인하려고 출력한다.
        println("배너 계산")
        // 블록의 마지막 값이 banner의 값이 된다. 이때의 owner 값으로 고정된다.
        "설정 담당: $owner"
    }

    // get()을 직접 쓴 속성: 읽을 때마다 매번 새로 계산한다. 그래서 owner가 바뀌면 결과도 바뀐다.
    val currentBanner: String
        get() = "설정 담당: $owner"

    // this::owner.isInitialized: owner에 값이 이미 들어갔는지 안전하게 확인한다.
    fun isReady(): Boolean = this::owner.isInitialized
}

// 프로그램이 시작되는 곳.
fun main() {
    // 세 가지 입력(정상/공백/형식 오류)을 차례로 꺼내 text에 담아 반복한다.
    listOf("title=원두", "   ", "name=원두").forEach { text ->
        // 입력 문자열로 reader를 만든다.
        val reader = RecordingReader(text)
        // 읽고 판단한 뒤 결과 문장을 출력한다.
        println(configMessage(loadConfig(reader)))
        // use 덕분에 true가 출력된다.
        println("닫힘=${reader.closed}")
    }

    // 실패 실험용 reader를 만든다.
    val failing = RecordingReader("title=커피")
    // try: 예외가 날 수 있는 코드를 감싼다.
    try {
        // 이 함수는 항상 예외를 던진다.
        failAfterRead(failing)
    // 던져진 IllegalStateException을 여기서 받아 프로그램이 멈추지 않게 한다.
    } catch (ex: IllegalStateException) {
        // 예외에 담긴 메시지("읽은 뒤 실패")를 출력한다.
        println("상태 오류=${ex.message}")
    }
    // 예외가 나도 use가 닫아주었으므로 true.
    println("닫힘=${failing.closed}")

    // 세션 객체를 만든다. 아직 owner는 비어 있다.
    val session = ConfigSession()
    // owner가 없으니 false.
    println("준비됨=${session.isReady()}")
    // owner에 값을 넣는다.
    session.owner = "kim"
    // 이제 true.
    println("준비됨=${session.isReady()}")
    // 처음 사용: "배너 계산"이 찍히고 "설정 담당: kim"이 출력된다.
    println(session.banner)
    // owner를 바꾼다.
    session.owner = "lee"
    // lazy는 이미 계산된 값을 재사용하므로 여전히 "kim"이 나오고, "배너 계산"도 다시 찍히지 않는다.
    println(session.banner)
    // get()으로 매번 계산하므로 바뀐 값 "lee"가 나온다.
    println(session.currentBanner)
}
