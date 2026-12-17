package mission06

import java.io.StringReader

class RecordingReader(text: String) : StringReader(text) {
    var closed: Boolean = false
        private set

    override fun close() {
        closed = true
        super.close()
    }
}

sealed interface ConfigResult {
    data class Loaded(val value: String) : ConfigResult
    data object Empty : ConfigResult
    data class Invalid(val line: String) : ConfigResult
}

fun loadConfig(reader: RecordingReader): ConfigResult {
    val text = reader.use { it.readText() }
    return when {
        text.isBlank() -> ConfigResult.Empty
        text.startsWith("title=") -> ConfigResult.Loaded(text.removePrefix("title="))
        else -> ConfigResult.Invalid(text)
    }
}

fun configMessage(result: ConfigResult): String = when (result) {
    is ConfigResult.Loaded -> "제목: ${result.value}"
    ConfigResult.Empty -> "설정 없음"
    is ConfigResult.Invalid -> "형식 오류: ${result.line}"
}

fun failAfterRead(reader: RecordingReader): String =
    reader.use {
        it.readText()
        error("읽은 뒤 실패")
    }

class ConfigSession {
    lateinit var owner: String

    val banner: String by lazy {
        println("배너 계산")
        "설정 담당: $owner"
    }

    val currentBanner: String
        get() = "설정 담당: $owner"

    fun isReady(): Boolean = this::owner.isInitialized
}

fun main() {
    listOf("title=원두", "   ", "name=원두").forEach { text ->
        val reader = RecordingReader(text)
        println(configMessage(loadConfig(reader)))
        println("닫힘=${reader.closed}")
    }

    val failing = RecordingReader("title=커피")
    try {
        failAfterRead(failing)
    } catch (ex: IllegalStateException) {
        println("상태 오류=${ex.message}")
    }
    println("닫힘=${failing.closed}")

    val session = ConfigSession()
    println("준비됨=${session.isReady()}")
    session.owner = "kim"
    println("준비됨=${session.isReady()}")
    println(session.banner)
    session.owner = "lee"
    println(session.banner)
    println(session.currentBanner)
}