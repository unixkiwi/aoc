package days

import Day
import kotlin.math.abs

class Day02 : Day(2) {
    val instructions = input.first()

    private val charMap = listOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun part1(): Int = calculateDistForInput(instructions)

    override fun part2(): Int {
        var rearrangedInst = ""

        val remInst = instructions.map { charMap.indexOf(it) }.toMutableList()

        var currIndex = 0

        while (remInst.isNotEmpty()) {
            val maxVal = remInst.toSet()
                .map { it to calculateDist(currIndex, it) }.maxBy { it.second }.first

            remInst.remove(maxVal)
            rearrangedInst += charMap[maxVal]
            currIndex = maxVal
        }

        return calculateDistForInput(rearrangedInst)
    }

    private fun calculateDistForInput(input: String): Int {
        var sum = 0

        var currIndex = 0

        input.forEach {
            val value = charMap.indexOf(it)
            sum += calculateDist(currIndex, value)

            currIndex = value
        }

        return sum
    }

    private fun calculateDist(start: Int, value: Int): Int =
        if (value > start) value - start
        else 6 - abs(value - start)
}