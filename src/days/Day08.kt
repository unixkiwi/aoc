package days

import Day

class Day08 : Day(8) {
    override fun part1(): String {
        var seed = input[0].removePrefix("Seed: ")
        val start = input[1].removePrefix("Password start: ").toInt()
        val len = input[2].removePrefix("Password length: ").toInt()

        var iter = 0
        while (seed.length < start+len) {
            iter++

            seed += seed.substring(iter-1, iter-1+iter).reversed()
        }

        return seed.substring(start-1, start-1+len)
    }
}