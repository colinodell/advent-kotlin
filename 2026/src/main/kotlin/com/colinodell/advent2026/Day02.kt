package com.colinodell.advent2026

class Day02(input: String) {
    private var program = input.toList()

    // optimization: `r` goes at the end to simplify part 2
    private val waypointOrder = "oygbvr"

    private fun solve(program: List<Char>) = (listOf('r') + program)
        .map { waypointOrder.indexOf(it) }
        .zipWithNext { from, to -> (to - from - 1).mod(waypointOrder.length) + 1 }
        .sum()

    fun solvePart1() = solve(program)
    fun solvePart2() = solve(program.sortedByDescending { waypointOrder.indexOf(it) })
}
