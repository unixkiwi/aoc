package days

import Day

class Day06 : Day(6) {
    private data class GridPosition(val x: Int, val y: Int)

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

    override fun part2(): String {
        val points = buildPoints()
        val positions = buildGridPositions(points)
        val targetPositions = mapOf(
            1 to GridPosition(47, 30),
            2 to GridPosition(29, 59),
            3 to GridPosition(56, 35)
        )

        val orientation = (0 ..7).firstOrNull { rotation ->
            val rotatedOne = orient(positions.getValue(1), rotation)
            val offsetX = targetPositions.getValue(1).x - rotatedOne.x
            val offsetY = targetPositions.getValue(1).y - rotatedOne.y

            targetPositions.all { (id, target) ->
                val transformed = orient(positions.getValue(id), rotation)
                transformed.x + offsetX == target.x &&
                    transformed.y + offsetY == target.y
            }
        } ?: return ""

        val transformed = orient(positions.getValue(2026), orientation)
        val transformedOne = orient(positions.getValue(1), orientation)
        val offsetX = targetPositions.getValue(1).x - transformedOne.x
        val offsetY = targetPositions.getValue(1).y - transformedOne.y

        return "(${transformed.x + offsetX}, ${transformed.y + offsetY})"
    }

    private fun buildPoints(): Map<Int, List<Int>> {
        val points = mutableMapOf<Int, MutableSet<Int>>()

        input.forEach { line ->
            val (pointText, connections) = line.split("-")
            val point = pointText.toInt()

            connections.split(",").map { it.toInt() }.forEach { neighbour ->
                points.getOrPut(point) { mutableSetOf() }.add(neighbour)
                points.getOrPut(neighbour) { mutableSetOf() }.add(point)
            }
        }

        return points.mapValues { it.value.toList() }
    }

    private fun buildGridPositions(points: Map<Int, List<Int>>): Map<Int, GridPosition> {
        val corners = points.filterValues { it.size == 2 }.keys.toList()
        val (cornerA, cornerB, width) = corners
            .flatMapIndexed { index, a ->
                corners.drop(index + 1).map { b ->
                    Triple(a, b, bfs(a, points).getValue(b))
                }
            }
            .minBy { it.third }

        val fromA = bfs(cornerA, points)
        val fromB = bfs(cornerB, points)

        return points.keys.associateWith { id ->
            val distanceA = fromA.getValue(id) // = x+y
            val distanceB = fromB.getValue(id) // = width-x+y
            val xNumerator = distanceA - distanceB + width // = 2x
            val yNumerator = distanceA + distanceB - width // = 2y

            GridPosition(xNumerator / 2, yNumerator / 2)
        }
    }

    private fun orient(position: GridPosition, orientation: Int): GridPosition =
        when (orientation) {
            0 -> GridPosition(position.x, position.y)
            1 -> GridPosition(position.x, -position.y)
            2 -> GridPosition(-position.x, position.y)
            3 -> GridPosition(-position.x, -position.y)
            4 -> GridPosition(position.y, position.x)
            5 -> GridPosition(position.y, -position.x)
            6 -> GridPosition(-position.y, position.x)
            else -> GridPosition(-position.y, -position.x)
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