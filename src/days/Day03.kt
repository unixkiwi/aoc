package days

import Day

class Day03 : Day(3) {
    val data: List<List<Boolean>> by lazy {
        input.map { row -> row.map { it == '#' } }
    }

    override fun part1(): Int {
        var squareCount = 0

        for (rowI in data.indices) {
            for (spotI in data[rowI].indices) {
                if (data[rowI][spotI]) {
                    for (i in 1 until data.size - spotI) {
                        try {
                            if (
                                data[rowI][spotI + i]
                                && data[rowI + i][spotI]
                                && data[rowI + i][spotI + i]
                            ) squareCount++
                        } catch (e: IndexOutOfBoundsException) {}
                    }
                }
            }
        }

        return squareCount
    }
}