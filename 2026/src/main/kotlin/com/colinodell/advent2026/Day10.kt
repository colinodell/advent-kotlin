package com.colinodell.advent2026

import com.colinodell.advent.Direction
import com.colinodell.advent.aStar
import com.colinodell.advent.bfs
import com.colinodell.advent.product
import com.colinodell.advent.toGrid

class Day10(input: String) {
    private val regions = input.split("\n\n").map { it.lines().toGrid() }
    private val robots = regions.map { r -> r.filter { it.value == '@' }.keys.toList() }
    private val shelters = regions.map { r -> r.filter { it.value == 'S' }.keys }

    private val shelterDistances = shelters.mapIndexed { i, s ->
        bfs(s) { pos ->
            Direction.entries.map { pos + it.vector() }.filter { it in regions[i] && regions[i][it] != '#' }
        }
    }

    fun solvePart1() = robots.mapIndexed { i, r -> r.sumOf { shelterDistances[i].getValue(it).toLong() } }.product()

    fun solvePart2() = regions.mapIndexed { i, region ->
        aStar(
            start = robots[i],
            reachedEnd = { shelters[i].containsAll(it) },
            nextStates = { s ->
                Direction.entries.mapNotNull { d ->
                    val next = s.map { r ->
                        val pos = r + d.vector()
                        if (pos in region && region[pos] != '#') pos else r
                    }
                    next.takeIf { it != s }
                }
            },
            heuristic = { s -> s.maxOf { shelterDistances[i].getValue(it) } },
        ).score()
    }.product()
}
