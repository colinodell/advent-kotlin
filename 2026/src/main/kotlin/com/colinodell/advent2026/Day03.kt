package com.colinodell.advent2026

import com.colinodell.advent.toGrid

class Day03(input: List<String>) {
    private val trees = input.toGrid(ignore = '.').keys

    fun solvePart1() = trees.sumOf { topLeft ->
        trees.count { bottomRight ->
            val d = bottomRight - topLeft
            d.x == d.y &&
                d.x > 0 &&
                topLeft + d.horizontal() in trees &&
                topLeft + d.vertical() in trees
        }
    }

    fun solvePart2() = trees.sumOf { a ->
        trees.count { b ->
            val side = (b - a).rotate90()
            a != b && a + side in trees && b + side in trees
        }
    } / 4
}
