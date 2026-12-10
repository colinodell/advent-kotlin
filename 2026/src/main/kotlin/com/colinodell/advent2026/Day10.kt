package com.colinodell.advent2026

import com.colinodell.advent.Direction
import com.colinodell.advent.Vector2
import com.colinodell.advent.aStar
import com.colinodell.advent.bfs
import com.colinodell.advent.positionsOf
import com.colinodell.advent.productOf
import com.colinodell.advent.toGrid

class Day10(input: String) {
    private val groups = input.split("\n\n").map { Group(it.lines()) }

    fun solvePart1() = groups.productOf { it.individualMoves().toLong() }

    fun solvePart2() = groups.productOf { it.broadcastMoves().toLong() }

    private class Group(lines: List<String>) {
        private val grid = lines.toGrid()
        private val robots = grid.positionsOf('@').toList()
        private val shelters = grid.positionsOf('S')

        private fun isOpen(p: Vector2) = grid[p].let { it != null && it != '#' }

        private fun neighbors(p: Vector2) = Direction.entries.map { p + it.vector() }.filter(::isOpen)

        private val distances = bfs(shelters, ::neighbors)

        fun individualMoves() = robots.sumOf { distances.getValue(it) }

        fun broadcastMoves() = aStar(
            start = robots,
            reachedEnd = { shelters.containsAll(it) },
            nextStates = { s ->
                Direction.entries.mapNotNull { d ->
                    s.map { r -> (r + d.vector()).takeIf(::isOpen) ?: r }.takeIf { it != s }
                }
            },
            heuristic = { s -> s.maxOf { distances.getValue(it) } },
        ).score()
    }
}
