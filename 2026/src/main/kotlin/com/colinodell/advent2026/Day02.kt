package com.colinodell.advent2026

class Day02(input: String) {
    private var program = input.toList()

    // optimization: `r` goes at the end to simplify part 2
    private val waypoints = "oygbvr".withIndex().associateBy({ it.value }, { it.index })

    private fun solve(program: List<Char>): Int {
        var moved = 0
        var lastWaypoint = 'r'

        for (nextWaypoint in program) {
            var distance = (6 + waypoints[nextWaypoint]!! - waypoints[lastWaypoint]!!) % 6
            if (distance == 0) {
                distance = 6
            }
            moved += distance
            lastWaypoint = nextWaypoint
        }

        return moved
    }

    fun solvePart1() = solve(program)
    fun solvePart2() = solve(program.sortedByDescending { s -> waypoints[s]!! })
}
