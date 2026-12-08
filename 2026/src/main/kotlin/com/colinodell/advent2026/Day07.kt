package com.colinodell.advent2026

import com.colinodell.advent.Vector2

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

    private fun resolve(name: String, byName: Map<String, Rule>): Vector2 = when (val rule = byName.getValue(name)) {
        is Rule.Fixed -> rule.pos
        is Rule.Offset -> resolve(rule.from, byName) + rule.d
        is Rule.Midpoint -> (resolve(rule.a, byName) + resolve(rule.b, byName)) / 2
    }
}
