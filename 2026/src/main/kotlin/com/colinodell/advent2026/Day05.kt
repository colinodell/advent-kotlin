package com.colinodell.advent2026

import com.colinodell.advent.firstUnchanged

class Day05(input: String) {
    typealias Button = (String) -> String

    private val buttons = input.split(' ').map(::parseButton)

    fun solvePart1() = generate()
        .take(4)
        .flatten()
        .mapTo(mutableSetOf(), String::toInt)
        .sum()

    fun solvePart2() = generate { it.length <= 4 }
        .runningFold(emptySet<String>()) { seen, displays -> seen + displays }
        .firstUnchanged()
        .sumOf { it.toInt() }

    private fun generate(allowed: (String) -> Boolean = { true }) = generateSequence(setOf("0")) { displays ->
        displays.flatMapTo(mutableSetOf()) { d -> buttons.map { it(d) }.filter(allowed) }
    }

    private fun parseButton(button: String): Button {
        val label = button.removeSurrounding("[", "]")

        return when {
            label.startsWith("*") -> label.drop(1).toInt().let { n -> numericOperation { it * n } }
            label.startsWith("/") -> label.drop(1).toInt().let { n -> numericOperation { it / n } }
            label.contains("->") -> label.split("->").let { (from, to) -> { d: String -> d.replace(from, to) } }
            label.all(Char::isDigit) -> { d -> if (d == "0") label else d + label }
            label == "oct" -> { d -> d.toInt().toString(8) }
            label == "bksp" -> { d -> d.dropLast(1).ifEmpty { "0" } }
            else -> throw IllegalArgumentException("Unknown button: $button")
        }
    }

    private fun numericOperation(op: (Int) -> Int): Button = { op(it.toInt()).toString() }
}
