package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsListOfString
import com.colinodell.advent.Vector2
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 6")
class Day06Test {
    private val exampleInput = inputAsListOfString("day06_example.txt")
    private val puzzleInput = inputAsListOfString("day06_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day06(exampleInput).solvePart1()).isEqualTo("6")
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day06(puzzleInput).solvePart1()).isEqualTo("1315")
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(
            Day06(exampleInput).solvePart2(
                "7",
                mapOf(
                    "1" to Vector2(11, 20),
                    "2" to Vector2(10, 22),
                    "3" to Vector2(12, 20),
                ),
            ),
        ).isEqualTo(Vector2(12, 22))
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(
            Day06(puzzleInput).solvePart2(
                "2026",
                mapOf(
                    "1" to Vector2(47, 30),
                    "2" to Vector2(29, 59),
                    "3" to Vector2(56, 35),
                ),
            ),
        ).isEqualTo(Vector2(33, 51))
    }
}
