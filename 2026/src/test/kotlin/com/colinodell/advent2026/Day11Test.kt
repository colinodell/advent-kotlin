package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsListOfString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 11")
class Day11Test {
    private val exampleInput = inputAsListOfString("day11_example.txt")
    private val puzzleInput = inputAsListOfString("day11_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day11(exampleInput).solvePart1()).isEqualTo(3545)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day11(puzzleInput).solvePart1()).isEqualTo(12252155L)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day11(exampleInput).solvePart2()).isEqualTo(40)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day11(puzzleInput).solvePart2()).isEqualTo(211632906308828)
    }
}
