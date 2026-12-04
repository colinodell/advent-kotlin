package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsListOfString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 4")
class Day04Test {
    private val exampleInput1 = inputAsListOfString("day04_example1.txt")
    private val exampleInput2 = inputAsListOfString("day04_example2.txt")
    private val puzzleInput = inputAsListOfString("day04_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day04(exampleInput1).solvePart1()).isEqualTo(16)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day04(puzzleInput).solvePart1()).isEqualTo(8124)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day04(exampleInput2).solvePart2()).isEqualTo(16)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day04(puzzleInput).solvePart2()).isEqualTo(1574)
    }
}
