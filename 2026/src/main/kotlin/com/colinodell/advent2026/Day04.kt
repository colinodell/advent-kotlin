package com.colinodell.advent2026

class Day04(private val input: List<String>) {

    fun solvePart1() = input.sumOf { fewestInstructions(it) }

    fun solvePart2() = fewestInstructions(input.joinToString(""))

    private fun fewestInstructions(barcode: String) = // Find the smallest period where...
        (1..barcode.length).first { period ->
            // Each "column" contains at most one fixed color (ignoring `?`)
            (0 until period).all { offset ->
                // The IntProgression passed to .slice() basically does the modulo math for us! =D
                (barcode.slice(offset until barcode.length step period).toSet() - '?').size <= 1
            }
        }
}
