package days

import kotlin.math.sqrt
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

    fun isqrt(a: Long): Long {
        require(a >= 0)
        var s = sqrt(a.toDouble()).toLong()
        while (s * s > a) s--
        while ((s + 1) * (s + 1) <= a) s++
        return s
    }

    fun getCharAt(seed: String, pos: Long): Char {
        var pos = pos
        val seedLen = seed.length
        while (pos >= seedLen) {
            val posAfterSeed = pos - seedLen
            val block = (isqrt(8*posAfterSeed+1)-1)/2
            val posInBlock = posAfterSeed - block * (block+1)/2
            pos = 2*block-posInBlock
        }
        return seed[pos.toInt()]
    }

    override fun part2(): String {
        val seed = input[0].removePrefix("Seed: ")
        val start = input[1].removePrefix("Password start: ").toInt()
        val len = input[2].removePrefix("Password length: ").toInt()

        var out = ""

        for (i in 100000000000000 + start..<100000000000000+start+len) {
            out += getCharAt(seed, i-1)
        }

        return out
    }
}