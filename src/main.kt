import days.*
import java.time.LocalDate

private val days = listOf(Day01(), Day02(), Day03(), Day04(), Day05(), Day06(), Day07(), Day08(), Day09()).associateBy { it.number }

fun main(args: Array<String>) {
    val dayNumber = args.getOrNull(0)?.let {
        it.toIntOrNull() ?: error("Invalid day: $it\nUsage: kotlin run -- [day] [part]")
    } ?: LocalDate.now().dayOfMonth

    val day = days[dayNumber]
        ?: error("Day $dayNumber is not registered. Available days: ${days.keys.sorted().joinToString()}")

    val part = args.getOrNull(1)?.let {
        it.toIntOrNull()?.takeIf { number -> number in 1..2 }
            ?: error("Invalid part: $it (expected 1 or 2)")
    }

    day.run(part)
}
