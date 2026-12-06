package com.colinodell.advent2026

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 5")
class Day05Test {
    private val exampleInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"
    private val puzzleInput = "[7] [*5] [1->9] [/3] [oct] [0->5] [9] [*9] [bksp]"

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day05(exampleInput).solvePart1()).isEqualTo(4268)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day05(puzzleInput).solvePart1()).isEqualTo(25836)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day05(exampleInput).solvePart2()).isEqualTo(35332647)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day05(puzzleInput).solvePart2()).isEqualTo(38417765)
    }
}
