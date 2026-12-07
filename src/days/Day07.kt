package days

import Day

class Day07 : Day(7) {
    data class Point(val x: Int, val y: Int)

    override fun part1() {
        val points = mutableMapOf<String, Point>()
        val coordInput = mutableMapOf<String, String>()

        input.forEach { line ->
            val parts = line.split(" ").toMutableList()
            val iden = parts.removeFirst()
            parts.removeFirst()

            if (line.contains("at")) {
                val coords = parts.last().split(",").map { it.toInt() }

                points[iden] = Point(coords[0], coords[1])
            } else {
                coordInput[iden] = parts.joinToString(" ")
            }
        }

        println(solveFor("SHOVEL", points, coordInput))

    }

    private fun solveFor(target: String, coords: MutableMap<String, Point>, input: Map<String, String>): Point {
        if (coords.containsKey(target)) return coords[target]!!

        val line = input[target] ?: error("Target not found in input map")

        val parts = line.split(" ")

        if (line.contains("from")) {
            (val x, val y) = solveFor(parts[2], coords, input)
            val [xOff, yOff] = parts[0].split(",").map { it.toInt() }.toList()

            return Point(x + xOff, y + yOff)
        } else if (line.contains("between")) {
            (val x, val y) = solveFor(parts[1], coords, input)
            (val x1 = x, val y1 = y) = solveFor(parts[3], coords, input)

            return Point(x1 + (x - x1)/2, y1 + (y - y1)/2)
        }

        error("This shoud not happen")
    }
}