package days

import Day

class Day04 : Day(4) {
    override fun part1(): Int {
        var sum = 0

        input.forEach { code ->
            sum += getShortestInstructionLength(code)
        }

        return sum
    }

    override fun part2(): Int {
        val code = input.fold("") { acc, string -> acc + string }

        return getShortestInstructionLength(code)
    }

    fun getShortestInstructionLength(code: String): Int {
        chunkSize@ for (n in 1..code.length) {
            val chunks = code.chunked(n)

            for (i in 0 until n) {
                val chars = chunks.map { it.getOrNull(i) ?: '?' }.toSet().filter { it != '?' }

                if (chars.size > 1) continue@chunkSize
            }

            return n
        }

        return 0
    }
}