package com.colinodell.advent2026

import com.colinodell.advent.Vector2
import com.microsoft.z3.Context
import com.microsoft.z3.RatNum
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status

class Day07(input: List<String>) {
    private sealed interface Rule {
        data class Fixed(val pos: Vector2) : Rule
        data class Offset(val from: String, val d: Vector2) : Rule
        data class Midpoint(val a: String, val b: String) : Rule
    }

    private val rules: List<Pair<String, Rule>> = input.map { line ->
        val (name, rest) = line.split(" is ")
        name to when {
            rest.startsWith("at ") -> Rule.Fixed(Vector2.fromString(rest.removePrefix("at ")))
            rest.startsWith("between ") -> rest.removePrefix("between ").split(" and ").let { (a, b) -> Rule.Midpoint(a, b) }
            rest.contains(" from ") -> rest.split(" from ").let { (d, from) -> Rule.Offset(from, Vector2.fromString(d)) }
            else -> throw IllegalArgumentException("Unsupported syntax: $line")
        }
    }

    fun solvePart1() = resolve("SHOVEL", rules.toMap())

    fun solvePart2() = solveWithZ3("X")

    private fun resolve(name: String, byName: Map<String, Rule>): Vector2 = when (val rule = byName.getValue(name)) {
        is Rule.Fixed -> rule.pos
        is Rule.Offset -> resolve(rule.from, byName) + rule.d
        is Rule.Midpoint -> (resolve(rule.a, byName) + resolve(rule.b, byName)) / 2
    }

    private fun solveWithZ3(target: String): Vector2 = Context().use { ctx ->
        val solver = ctx.mkSolver()
        // Reals, not ints: names the target doesn't depend on can be forced onto half-coordinates,
        // which makes the integer system unsatisfiable
        val vars = mutableMapOf<String, Pair<RealExpr, RealExpr>>()
        fun v(name: String) = vars.getOrPut(name) { ctx.mkRealConst("${name}_x") to ctx.mkRealConst("${name}_y") }
        fun num(n: Int) = ctx.mkReal(n)

        for ((name, rule) in rules) {
            val (px, py) = v(name)
            when (rule) {
                is Rule.Fixed -> {
                    solver.add(ctx.mkEq(px, num(rule.pos.x)))
                    solver.add(ctx.mkEq(py, num(rule.pos.y)))
                }
                is Rule.Offset -> {
                    val (fx, fy) = v(rule.from)
                    solver.add(ctx.mkEq(px, ctx.mkAdd(fx, num(rule.d.x))))
                    solver.add(ctx.mkEq(py, ctx.mkAdd(fy, num(rule.d.y))))
                }
                is Rule.Midpoint -> {
                    val (ax, ay) = v(rule.a)
                    val (bx, by) = v(rule.b)
                    solver.add(ctx.mkEq(ctx.mkMul(num(2), px), ctx.mkAdd(ax, bx)))
                    solver.add(ctx.mkEq(ctx.mkMul(num(2), py), ctx.mkAdd(ay, by)))
                }
            }
        }

        check(solver.check() == Status.SATISFIABLE) { "constraints are inconsistent" }

        val (tx, ty) = v(target)
        fun valueOf(e: RealExpr) = (solver.model.eval(e, false) as RatNum).let {
            check(it.bigIntDenominator.toInt() == 1) { "$target is not at an integer position" }
            it.bigIntNumerator.toInt()
        }
        val answer = Vector2(valueOf(tx), valueOf(ty))

        // The system leaves some names free, so make sure the target isn't one of them
        solver.add(ctx.mkOr(ctx.mkNot(ctx.mkEq(tx, num(answer.x))), ctx.mkNot(ctx.mkEq(ty, num(answer.y)))))
        check(solver.check() == Status.UNSATISFIABLE) { "$target is not uniquely determined" }

        answer
    }
}
