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

    override fun part2(): Int {
        var sum = 0

        for (y1 in data.indices) for (x1 in data[y1].indices) {
            if (!data[y1][x1]) continue

            for (y2 in data.indices) for (x2 in data[y2].indices) {
                if (y1 == y2 && x1 == x2) continue
                if (!data[y2][x2]) continue

                val dx = x2-x1
                val dy = y2-y1

                val x3 = x2-dy
                val y3 = y2+dx

                if (x3 > data[y1].size-1 || x3 < 0 || y3 > data.size-1 || y3 < 0 || !data[y3][x3]) continue

                val y4 = y3-dy
                val x4 = x3-dx

                if (x4 > data[y1].size-1 || x4 < 0 || y4 > data.size-1 || y4 < 0 || !data[y4][x4]) continue

                sum++
            }
        }

        sum /= 4

        return sum
    }
}