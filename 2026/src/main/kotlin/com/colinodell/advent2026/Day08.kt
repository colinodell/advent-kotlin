package com.colinodell.advent2026

class Day08(input: List<String>) {
    private val seed = input[0].substringAfter("Seed: ")
    private val start = input[1].substringAfter("Password start: ").toLong()
    private val length = input[2].substringAfter("Password length: ").toInt()

    fun solvePart1() = passwordAt(start)

    fun solvePart2() = passwordAt(start + 100_000_000_000_000L)

    private fun passwordAt(from: Long) = (from until from + length).map(::charAt).joinToString("")

    // Every character past the seed is a copy of an earlier one, so follow those copies back until we land in the seed
    private tailrec fun charAt(p: Long): Char {
        if (p <= seed.length) return seed[p.toInt() - 1]

        var blockStart = seed.length.toLong()
        var n = 1L
        while (blockStart + n < p) {
            blockStart += n
            n++
        }

        return charAt(blockStart + 2 * n - p)
    }
}
