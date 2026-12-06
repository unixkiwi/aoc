package days

import Day
import kotlin.math.sqrt

class Day06 : Day(6) {
    data class Point(val id: Int, val neighbours: MutableSet<Int> = mutableSetOf())

    override fun part1(): Int {
        val points = mutableMapOf<Int, MutableList<Int>>()

        input.forEach { line ->
            val (pointText, connections) = line.split("-")
            val point = pointText.toInt()

            connections.split(",").map { it.toInt() }.forEach { neighbour ->
                val neighbours = points.getOrPut(point) { mutableListOf() }
                if (neighbour !in neighbours) neighbours.add(neighbour)

                val neighbourList = points.getOrPut(neighbour) { mutableListOf() }
                if (point !in neighbourList) neighbourList.add(point)
            }
        }

        val corners = points.filterValues { it.size == 2 }
        println("Corners: $corners")

        val startCorner = corners.entries.first().key

        val distancesAvg = points.keys.associateWith { point ->
            val distances = bfs(point, points)
            distances.values.average()
        }

        return distancesAvg.minBy { it.value }.key
    }

    fun bfs(start: Int, points: Map<Int, List<Int>>): Map<Int, Int> {
        val distances = points.map { it.key to -1 }.toMap().toMutableMap()
        distances[start] = 0

        val queue = ArrayDeque(listOf(start))

        while (queue.isNotEmpty()) {
            val curr = queue.removeFirst()

            for (n in points[curr] ?: emptyList()) {
                if (distances[n] == -1) {
                    distances[n] = distances[curr]?.plus(1) ?: 0
                    queue.addLast(n)
                }
            }
        }

        return distances
    }
}