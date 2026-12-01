package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsListOfInt
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 1")
class Day01Test {
    private val exampleInput = inputAsListOfInt("day01_example.txt")
    private val puzzleInput = inputAsListOfInt("day01_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day01(exampleInput).solvePart1()).isEqualTo(186276)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day01(puzzleInput).solvePart1()).isEqualTo(39288496)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day01(exampleInput).solvePart2()).isEqualTo(193050)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day01(puzzleInput).solvePart2()).isEqualTo(102181716)
    }
}
