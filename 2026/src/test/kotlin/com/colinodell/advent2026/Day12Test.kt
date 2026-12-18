package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 12")
class Day12Test {
    private val exampleInput = inputAsText("day12_example.txt")
    private val puzzleInput = inputAsText("day12_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day12(exampleInput).solvePart1()).isEqualTo(19472200)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day12(puzzleInput).solvePart1()).isEqualTo(929319119104322L)
    }
}
