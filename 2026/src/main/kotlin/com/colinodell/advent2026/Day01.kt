package com.colinodell.advent2026

import com.colinodell.advent.*

class Day01(input: List<Int>) {
    private val mostCommon = input.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.map { it.key }

    fun solvePart1(): Int = mostCommon.take(3).productOf { it }

    fun solvePart2(): Int = mostCommon.takeLast(3).productOf { it }
}
