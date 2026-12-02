package days

import Day
import kotlin.math.abs

class Day02 : Day(2) {
    val instructions = input.first()

    private val charMap = listOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun part1(): Int {
        var sum = 0

        var currIndex = 0

        instructions.forEach {
            val value = charMap.indexOf(it)
            sum += calculateDist(currIndex, value)

            currIndex = value
        }

        return sum
    }

    override fun part2() {
    }

    private fun calculateDist(start: Int, value: Int): Int =
        if (value > start) value - start
        else 6 - abs(value - start)
}