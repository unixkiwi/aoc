package days

import Day

class Day01 : Day(1) {
    private val ids by lazy {
        input.map { it.toInt() }
    }

    override fun part1(): Long {
        val counts = ids.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.take(3)
        return counts.fold(1L) { acc, entry -> acc * entry.key }
    }

    override fun part2(): Long {
        val counts = ids.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.reversed().take(3)
        return counts.fold(1L) { acc, entry -> acc * entry.key }
    }
}