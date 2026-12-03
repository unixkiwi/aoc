import java.io.File
import java.time.LocalTime
import kotlin.time.measureTimedValue

abstract class Day(val number: Int) {
    protected val input: List<String> by lazy {
        File("inputs/day-${number.toString().padStart(2, '0')}.txt").readLines()
    }

    open fun part1(): Any? = null
    open fun part2(): Any? = null

    fun run(part: Int? = null) {
        val parts = if (part == null) listOf(1, 2) else listOf(part)

        parts.forEach { partNumber ->
            val timed = measureTimedValue {
                when (partNumber) {
                    1 -> part1()
                    2 -> part2()
                    else -> error("Invalid part: $partNumber")
                }
            }

            val answer = timed.value
            val elapsed = timed.duration

            if (answer !is Unit) {
                val result = answer ?: "not implemented"
                println(
                    "Day ${number.toString().padStart(2, '0')} " +
                            "part $partNumber: $result (${elapsed.inWholeMilliseconds}ms)"
                )
            }
        }
    }
}