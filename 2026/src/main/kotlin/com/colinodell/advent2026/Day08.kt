package com.colinodell.advent2026

import com.colinodell.advent.log

class Day08(input: List<String>) {
    private val seed = input[0].substringAfter("Seed: ")
    private val start = input[1].substringAfter("Password start: ").toInt()
    private val length = input[2].substringAfter("Password length: ").toInt()

    private data class State(val password: String, val round: Int)

    private val password = generateSequence(State(seed, 0)) {
        State(it.password + it.password.substring(it.round, it.round * 2 + 1).reversed(), it.round + 1).log()
    }

    fun solvePart1() = password.first { it.password.length >= start - 1 + length }.password.substring(start - 1, start - 1 + length)
}
