package days

import Day
import com.microsoft.z3.Context
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status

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

    data class PointVars(val x: RealExpr, val y: RealExpr)

    class GeometrySolver(private val ctx: Context) {
        private val solver = ctx.mkSolver()
        private val points = mutableMapOf<String, PointVars>()

        fun point(name: String): PointVars = points.getOrPut(name) {
            PointVars(ctx.mkRealConst("${name}x"), ctx.mkRealConst("${name}y"))
        }

        fun parseAndAdd(statement: String) {
            val clean = statement.trim()

            Regex("""^(\w+)\s+is at\s+(-?\d+),\s*(-?\d+)$""").matchEntire(clean)?.let { m ->
                val (p, x, y) = m.destructured
                val pt = point(p)
                solver.add(
                    ctx.mkEq(pt.x, ctx.mkReal(x.toInt())),
                    ctx.mkEq(pt.y, ctx.mkReal(y.toInt()))
                )
                return
            }

            Regex("""^(\w+)\s+is between\s+(\w+)\s+and\s+(\w+)$""").matchEntire(clean)?.let { m ->
                val (target, p1, p2) = m.destructured
                val t = point(target); val a = point(p1); val b = point(p2)
                val two = ctx.mkReal(2)
                solver.add(
                    ctx.mkEq(t.x, ctx.mkDiv(ctx.mkAdd(a.x, b.x), two)),
                    ctx.mkEq(t.y, ctx.mkDiv(ctx.mkAdd(a.y, b.y), two))
                )
                return
            }

            Regex("""^(\w+)\s+(?:is|=)\s+([+-]?\d+),\s*([+-]?\d+)\s+from\s+(\w+)$""").matchEntire(clean)?.let { m ->
                val [target, dx, dy, base] = m.destructured
                val t = point(target); val b = point(base)
                solver.add(
                    ctx.mkEq(t.x, ctx.mkAdd(b.x, ctx.mkReal(dx.toInt()))),
                    ctx.mkEq(t.y, ctx.mkAdd(b.y, ctx.mkReal(dy.toInt())))
                )
                return
            }

            throw IllegalArgumentException("Unrecognized rule: $clean")
        }

        fun solveFor(targetName: String) {
            if (solver.check() == Status.SATISFIABLE) {
                val model = solver.model
                val pt = point(targetName)
                println("$targetName is at (${model.evaluate(pt.x, false)}, ${model.evaluate(pt.y, false)})")
            } else {
                println("No solution found.")
            }
        }
    }

    override fun part2() {
        Context().use { ctx ->
            val geo = GeometrySolver(ctx)
            input.forEach { geo.parseAndAdd(it) }
            geo.solveFor("SHOVEL")
        }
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