package days

import Day

class Day09 : Day(9) {
    private data class ConnectionState(
        val left: Boolean,
        val right: Boolean,
        val top: Boolean,
        val bottom: Boolean
    )

    class Connection(
        var left: Boolean = false,
        var right: Boolean = false,
        var top: Boolean = false,
        var bottom: Boolean = false,
        val pre: Boolean = false
    ) {
        override fun toString(): String {
            return "Top: $top Bottom: $bottom Left: $left Right: $right"
        }

        fun isDmg(): Boolean {
            return left && right && top && bottom
        }
    }

    fun left(x: Int, y: Int, grid: Array<Array<Connection>>, ignoreDmg: Boolean = true): Boolean {
        return if (x - 1 < 0) false
        else grid[x - 1][y].right && (ignoreDmg || !grid[x - 1][y].isDmg())
    }

    fun right(x: Int, y: Int, grid: Array<Array<Connection>>, ignoreDmg: Boolean = true): Boolean {
        return if (x + 1 >= grid.size) false
        else grid[x + 1][y].left && (ignoreDmg || !grid[x + 1][y].isDmg())
    }

    fun above(x: Int, y: Int, grid: Array<Array<Connection>>, ignoreDmg: Boolean = true): Boolean {
        return if (y - 1 < 0) false
        else grid[x][y - 1].bottom && (ignoreDmg || !grid[x][y - 1].isDmg())
    }

    fun below(x: Int, y: Int, grid: Array<Array<Connection>>, ignoreDmg: Boolean = true): Boolean {
        return if (y + 1 >= grid.first().size) false
        else grid[x][y + 1].top && (ignoreDmg || !grid[x][y + 1].isDmg())
    }

    private fun snapshot(grid: Array<Array<Connection>>): List<List<ConnectionState>> =
        grid.map { column ->
            column.map { ConnectionState(it.left, it.right, it.top, it.bottom) }
        }

    override fun part1() {
        val lines = input
        val height = lines.size
        val width = lines.first().length

        val grid = Array(width) { x ->
            Array<Connection>(height) { y ->
                when (lines[y][x]) {
                    '#' -> Connection(pre = true)
                    'F' -> Connection(bottom = true, right = true, pre = true)
                    '7' -> Connection(bottom = true, left = true, pre = true)
                    'L' -> Connection(top = true, right = true, pre = true)
                    'J' -> Connection(top = true, left = true, pre = true)
                    '|' -> Connection(top = true, bottom = true, pre = true)
                    '-' -> Connection(left = true, right = true, pre = true)
                    else -> Connection(left = true, right = true, top = true, bottom = true)
                }
            }
        }

        do {
            val before = snapshot(grid)
            for (x in 0 until width) {
                for (y in 0 until height) {
                    if (grid[x][y].pre) continue
                    val open = listOf(left(x, y, grid), right(x, y, grid), above(x, y, grid), below(x, y, grid))

                    if (open.count { it } == 2) {
                        grid[x][y].left = open[0]
                        grid[x][y].right = open[1]
                        grid[x][y].top = open[2]
                        grid[x][y].bottom = open[3]
                    }

                    val openNotDmg = listOf(
                        left(x, y, grid, false),
                        right(x, y, grid, false),
                        above(x, y, grid, false),
                        below(x, y, grid, false)
                    )

                    if (openNotDmg.count { it } == 2) {
                        grid[x][y].left = openNotDmg[0]
                        grid[x][y].right = openNotDmg[1]
                        grid[x][y].top = openNotDmg[2]
                        grid[x][y].bottom = openNotDmg[3]
                    }
                }
            }
        } while (snapshot(grid) != before)

        printGrid(grid)

        var sum = 0L

        for (x in 0 until width) {
            for (y in 0 until height) {
                val basePrintTime = getFactor(x, y, grid)
                val positionFactor = 1 + y + 1000L * x
                sum += basePrintTime * positionFactor
            }
        }

        println("Sum: $sum")
    }

    fun printGrid(grid: Array<Array<Connection>>) {
        for (y in grid.first().indices) {
            for (x in grid.indices) {
                val connection = grid[x][y]
                when {
                    connection.left && connection.right && connection.top && connection.bottom -> print(".")
                    connection.left && connection.right -> print("-")
                    connection.top && connection.bottom -> print("|")
                    connection.top && connection.left -> print("J")
                    connection.bottom && connection.left -> print("7")
                    connection.bottom && connection.right -> print("F")
                    connection.top && connection.right -> print("L")
                    !connection.left && !connection.right && !connection.top && !connection.bottom -> print("#")
                    else -> print("x")
                }
            }
            println()
        }
    }

    fun getFactor(x: Int, y: Int, grid: Array<Array<Connection>>): Int {
        val connection = grid[x][y]

        return when {
            connection.left && connection.right && connection.top && connection.bottom -> 0
            connection.left && connection.right -> 3
            connection.top && connection.bottom -> 2
            connection.top && connection.left -> 13
            connection.bottom && connection.left -> 7
            connection.bottom && connection.right -> 5
            connection.top && connection.right -> 11
            else -> 0
        }
    }
}