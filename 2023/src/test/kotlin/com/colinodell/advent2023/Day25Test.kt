package com.colinodell.advent2023

import com.colinodell.advent.*
import com.colinodell.advent.Inputs.inputAsListOfString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 25: Snowverload")
class Day25Test {
    private val exampleInput = inputAsListOfString("day25_example.txt")
    private val puzzleInput = inputAsListOfString("day25_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day25(exampleInput).solvePart1()).isEqualTo(54)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day25(puzzleInput).solvePart1()).isEqualTo(533628)
    }
}
