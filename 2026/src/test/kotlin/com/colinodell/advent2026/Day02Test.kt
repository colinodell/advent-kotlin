package com.colinodell.advent2026

import com.colinodell.advent.Inputs.inputAsString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Day 2")
class Day02Test {
    private val puzzleInput = inputAsString("day02_input.txt")

    @Test
    fun `Part 1 - Example`() {
        assertThat(Day02("obbvb").solvePart1()).isEqualTo(16)
        assertThat(Day02("roygbv").solvePart1()).isEqualTo(11)
        assertThat(Day02("vbgyor").solvePart1()).isEqualTo(30)
        assertThat(Day02("vvvvvv").solvePart1()).isEqualTo(35)
    }

    @Test
    fun `Part 1 - Actual`() {
        assertThat(Day02(puzzleInput).solvePart1()).isEqualTo(3665)
    }

    @Test
    fun `Part 2 - Example`() {
        assertThat(Day02("rybryb").solvePart2()).isEqualTo(32)
        assertThat(Day02("vrvbvg").solvePart2()).isEqualTo(33)
        assertThat(Day02("groovyyoyo").solvePart2()).isEqualTo(55)
        assertThat(Day02("roygbvroygbvroygbv").solvePart2()).isEqualTo(103)
    }

    @Test
    fun `Part 2 - Actual`() {
        assertThat(Day02(puzzleInput).solvePart2()).isEqualTo(6031)
    }
}
