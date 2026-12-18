package com.colinodell.advent2026

import com.colinodell.advent.Direction
import com.colinodell.advent.Grid
import com.colinodell.advent.Vector2
import com.colinodell.advent.aStar
import com.colinodell.advent.bfs
import com.colinodell.advent.toGrid
import com.colinodell.advent.width

class Day12(input: String) {
    private val rooms = input.split("\n\n\n").associate {
        val (header, template, layout) = it.split("\n\n", limit = 3)
        header.substringAfter('"').first() to Room(template.lines().toGrid(), layout.lines().toGrid())
    }

    fun solvePart1() = (0..8)
        .fold(rooms.mapValues { it.value.mundaneCosts }) { costs, _ -> rooms.mapValues { it.value.expandedCosts(costs) } }
        .getValue('T')
        .getValue(Direction.WEST to Direction.EAST)

    // Shortest walk between two doors of a (possibly expanded) room; unreachable pairs are absent
    private typealias DoorCosts = Map<Pair<Direction, Direction>, Long>

    private class Room(val template: Grid<Char>, val layout: Grid<Char>) {
        val mundaneCosts = doorCosts({ doorPosition(layout, it) }) { start ->
            bfs(listOf(start)) { pos -> pos.neighbors().filter { layout[it] == '.' } }
        }

        // Only the center opening of each side matters
        fun expandedCosts(childCosts: Map<Char, DoorCosts>): DoorCosts {
            data class Door(val child: Vector2, val side: Direction)

            fun costsWithin(child: Vector2) = childCosts.getValue(template.getValue(child))

            return doorCosts({ Door(doorPosition(template, it), it) }) { start ->
                aStar(
                    start = start,
                    reachedEnd = { false },
                    nextStates = { (child, side) ->
                        val through = costsWithin(child).keys.filter { it.first == side }.map { Door(child, it.second) }
                        val across =
                            (child + side.vector()).takeIf { it in template }?.let { Door(it, side.opposite()) }
                        through + listOfNotNull(across)
                    },
                    cost = { a, b -> if (a.child == b.child) costsWithin(a.child).getValue(a.side to b.side) else 1 },
                ).costs()
            }
        }

        private fun doorPosition(grid: Grid<Char>, side: Direction): Vector2 {
            val half = grid.width() / 2
            return Vector2(half, half) + side.vector() * half
        }

        private inline fun <D> doorCosts(doorOn: (Direction) -> D, costsFrom: (D) -> Map<D, Number>): DoorCosts = Direction.entries.flatMap { from ->
            val costs = costsFrom(doorOn(from))
            (Direction.entries - from).mapNotNull { to -> costs[doorOn(to)]?.let { (from to to) to it.toLong() } }
        }.toMap()
    }
}
