package com.colinodell.advent2026

import com.colinodell.advent.Vector2
import com.colinodell.advent.sqrt

class Day06(input: List<String>) {
    private typealias Wiring = Map<String, Set<String>>

    private val lights: Wiring = input
        .flatMap { line ->
            val (a, others) = line.split("-")
            others.split(",").flatMap { b -> listOf(a to b, b to a) }
        }
        .groupBy({ it.first }, { it.second })
        .mapValues { it.value.toSet() }

    fun solvePart1() = generateSequence(lights, ::peel).first { it.size == 1 }.keys.single()

    fun solvePart2(target: String, known: Map<String, Vector2>): Vector2 {
        val w = lights.size.sqrt() - 1
        val fromCorner = lights.filterValues { it.size == 2 }.keys.associateWith(::distancesFrom)
        val (anchor, anchorAt) = known.entries.first()

        return fromCorner.keys
            .flatMap { a -> fromCorner.keys.map { b -> a to b } }
            .filter { (a, b) -> fromCorner.getValue(a).getValue(b) == w }
            .firstNotNullOf { (a, b) ->
                val fromA = fromCorner.getValue(a)
                val fromB = fromCorner.getValue(b)

                fun pos(id: String) = Vector2(
                    (fromA.getValue(id) - fromB.getValue(id) + w) / 2,
                    (fromA.getValue(id) + fromB.getValue(id) - w) / 2,
                )

                val offset = anchorAt - pos(anchor)
                (pos(target) + offset).takeIf { known.all { (id, at) -> pos(id) + offset == at } }
            }
    }

    // Strips the outer ring of lights
    private fun peel(wiring: Wiring): Wiring {
        val inner = wiring.filterValues { it.size == 4 }.keys
        return inner.associateWith { wiring.getValue(it) intersect inner }
    }

    private fun distancesFrom(start: String): Map<String, Int> {
        val distances = mutableMapOf(start to 0)
        val queue = ArrayDeque(listOf(start))

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            val currentDistance = distances[current]!!

            lights[current]?.forEach { neighbor ->
                if (neighbor !in distances) {
                    distances[neighbor] = currentDistance + 1
                    queue.add(neighbor)
                }
            }
        }

        return distances
    }
}
