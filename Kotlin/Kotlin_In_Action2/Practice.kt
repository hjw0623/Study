/**
 * Kotlin in Action 2 - 실습용
 * 여기서 코드 실행: main() 또는 각 함수 옆 Run 버튼
 */

fun main() {
    // TODO: 여기서 실습 코드 작성
    println(Color.RED.getWarmthFormSensor())
}

// ========== 연습용 함수 (원하는 것만 주석 해제해서 사용) ==========

fun 연습_식과문() {
    // 1) if는 식 → 값을 반환하므로 변수에 대입 가능
    val result = if (true) "참" else "거짓"
    println("if 식: $result")

    val a = 10
    val b = 20
    val max = if (a > b) a else b
    println("max: $max")

    // 2) 블록의 마지막 식이 전체 값
    val blockValue = if (a > 0) {
        println("a는 양수")
        a * 2
    } else {
        println("a는 0 이하")
        0
    }
    println("blockValue: $blockValue")

    // 3) when도 식
    val grade = when (max) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        else -> "F"
    }
    println("grade: $grade")

    // 4) try도 식 (마지막 식이 결과)
    val num = try {
        "123".toInt()
    } catch (e: NumberFormatException) {
        0
    }
    println("num: $num")

    // 5) 대입은 문 → 값이 아니므로 아래처럼 쓸 수 없음
    // val x = (var y = 10)  // 컴파일 에러
}

fun 연습_동등성() {
     val a = "정우"
     val b = "정우"
     val c = a
     println("a == b: ${a == b}")
     println("a === b: ${a === b}")
     println("a === c: ${a === c}")
}

fun 연습_프로퍼티() {
     val p = Person("이름", 20)
     println(p.name)
}

class Person(val name: String, var age: Int)


enum class Color(
    val r: Int,
    val g: Int,
    val b: Int,
) {
    RED(255, 0, 0),
    GREEN(0, 255, 0),
    BLUE(0, 0, 255),
    ORANGE(255, 165, 0);

    fun measureColor() = Color.ORANGE

    fun getWarmthFormSensor(): String {
        val color = measureColor()

        return when (color) {
            Color.RED, Color.ORANGE -> "warm"
            Color.GREEN, Color.BLUE -> "cold"
        }
    }
}


