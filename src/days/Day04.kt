package days

import Day

class Day04 : Day(4) {
    override fun part1(): Int {
        var sum = 0

        input.forEach { code ->
            println("Processing: $code")

            chunkSize@ for (n in 1..code.length) {
                val chunks = code.chunked(n)

                for (i in 0 until n) {
                    val chars = chunks.map { it.getOrNull(i) ?: '?' }.toSet().filter { it != '?' }

                    if (chars.size > 1) continue@chunkSize
                }

                sum += n
                break
            }
        }

        return sum
    }
}