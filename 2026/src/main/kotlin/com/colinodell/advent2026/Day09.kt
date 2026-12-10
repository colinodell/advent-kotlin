package com.colinodell.advent2026

import com.colinodell.advent.Direction
import com.colinodell.advent.Grid
import com.colinodell.advent.Vector2
import com.colinodell.advent.positionsOf
import com.colinodell.advent.toGrid

class Day09(input: List<String>) {
    private val board = input.toGrid()

    private val connections = mapOf(
        '|' to setOf(Direction.NORTH, Direction.SOUTH),
        '-' to setOf(Direction.WEST, Direction.EAST),
        'F' to setOf(Direction.SOUTH, Direction.EAST),
        '7' to setOf(Direction.SOUTH, Direction.WEST),
        'L' to setOf(Direction.NORTH, Direction.EAST),
        'J' to setOf(Direction.NORTH, Direction.WEST),
    )

    private val printTimes = mapOf(
        '|' to 2,
        '-' to 3,
        'F' to 5,
        '7' to 7,
        'L' to 11,
        'J' to 13,
    )

    fun solvePart1() = score(deduce(board)!!)
    fun solvePart2() = score(solve(board)!!)

    private fun fits(grid: Grid<Char>, pos: Vector2): Collection<Char> {
        val neighbors = Direction.entries.associateWith { grid[pos + it.vector()] }
        val required = neighbors.filter { (d, c) -> d.opposite() in connections[c].orEmpty() }.keys
        val possible = required + neighbors.filterValues { it == '.' }.keys

        return connections.filterValues { it.containsAll(required) && possible.containsAll(it) }.keys
    }

    // A tile's fits only depend on its neighbors, so only tiles next to the [guess] need rechecking (null = check everything)
    private fun deduce(inputGrid: Grid<Char>, guess: Pair<Vector2, Char>? = null): Grid<Char>? {
        val grid = inputGrid.toMutableMap()
        guess?.let { (pos, c) -> grid[pos] = c }
        val queue = ArrayDeque(guess?.first?.neighbors() ?: grid.positionsOf('.'))

        while (queue.isNotEmpty()) {
            val pos = queue.removeFirst()
            if (grid[pos] != '.') continue

            val fits = fits(grid, pos)
            when (fits.size) {
                0 -> return null
                1 -> {
                    grid[pos] = fits.single()
                    queue.addAll(pos.neighbors())
                }
            }
        }

        return grid
    }

    private fun solve(inputGrid: Grid<Char>, guess: Pair<Vector2, Char>? = null): Grid<Char>? {
        val grid = deduce(inputGrid, guess) ?: return null

        val tbd = grid.positionsOf('.')
        if (tbd.isEmpty()) return grid.takeIf { isSingleLoop(it) }

        // A closed loop can't be part of the single circuit while other tiles still need filling
        // Any walk that doesn't close a loop proves every tile it passed is on an open chain, so those don't need walking again
        val placed = inputGrid.filter { it.value == '.' && it.key !in tbd }.keys
        val walked = mutableSetOf<Vector2>()
        if (placed.any { it !in walked && loopSize(grid, it, walked) != null }) return null

        // Branch from the most constrained point; after deducing, nothing has fewer than 2 fits
        val pos = tbd.firstOrNull { fits(grid, it).size == 2 } ?: tbd.minBy { fits(grid, it).size }

        return fits(grid, pos).firstNotNullOfOrNull { c ->
            solve(grid, pos to c)
        }
    }

    // Number of tiles in the loop through [start], or null if following the trace hits a dead end; every tile walked is added to [walked]
    private fun loopSize(grid: Grid<Char>, start: Vector2, walked: MutableSet<Vector2>? = null): Int? {
        var prev = start
        var pos = start + connections.getValue(grid.getValue(start)).first().vector()
        var size = 1
        walked?.add(start)

        while (pos != start) {
            walked?.add(pos)
            val next = connections[grid[pos]]?.map { pos + it.vector() } ?: return null
            if (prev !in next) return null

            prev = pos.also { pos = next.first { it != prev } }
            size++
        }

        return size
    }

    private fun isSingleLoop(grid: Grid<Char>): Boolean {
        val traces = grid.filterValues { it in connections }.keys
        return loopSize(grid, traces.first()) == traces.size
    }

    private fun score(grid: Grid<Char>) = grid.entries.sumOf { (pos, c) -> (printTimes[c] ?: 0) * (1L + pos.y + 1000 * pos.x) }
}
