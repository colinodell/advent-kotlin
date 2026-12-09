package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsListOfString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 9")
class Day09Test {
    private val exampleInput1 = inputAsListOfString("day09_example1.txt")
    private val exampleInput2 = inputAsListOfString("day09_example2.txt")
    private val puzzleInput = inputAsListOfString("day09_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day09(exampleInput1).solvePart1()).isEqualTo(290521)
        assertThat(Day09(exampleInput2).solvePart1()).isEqualTo(1853455)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day09(puzzleInput).solvePart1()).isEqualTo(8070255489L)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day09(exampleInput1).solvePart2()).isEqualTo(662985)
        assertThat(Day09(exampleInput2).solvePart2()).isEqualTo(2663193)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day09(puzzleInput).solvePart2()).isEqualTo(8748173892L)
    }
}
