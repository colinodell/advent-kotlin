package com.colinodell.advent2026

import com.colinodell.advent.overlap
import com.colinodell.advent.plus

class Day11(input: List<String>) {
    private val instructions = input.map(Instruction::parse)

    fun solvePart1() = instructions.fold(2026L) { acc, i -> i.apply(acc) }

    fun solvePart2() = instructions
        .fold(listOf(ReachableValues(-UNBOUNDED..UNBOUNDED, 1))) { reachable, instruction ->
            reachable.flatMap { instruction.apply(it) }.mergeOverlaps()
        }
        .filter { 2026L in it.values }
        .sumOf { it.inputCount }

    private companion object {
        // Stand-in for an unbounded range
        // (Can't use Long.MIN_VALUE/MAX_VALUE since they'd overflow once shifted)
        const val UNBOUNDED = 100_000_000_000_000_000L
    }

    private data class ReachableValues(val values: LongRange, val inputCount: Long)

    private fun List<ReachableValues>.mergeOverlaps(): List<ReachableValues> {
        val countChanges = sortedMapOf<Long, Long>()
        for ((values, inputCount) in this) {
            countChanges.merge(values.first, inputCount, Long::plus)
            countChanges.merge(values.last + 1, -inputCount, Long::plus)
        }

        val counts = countChanges.values.runningReduce(Long::plus)
        return countChanges.keys.zipWithNext()
            .zip(counts) { (start, end), count -> ReachableValues(start until end, count) }
            .filter { it.inputCount > 0 }
    }

    private sealed interface Operation {
        fun apply(value: Long): Long
        fun apply(values: LongRange): LongRange

        data class Add(val operand: Long) : Operation {
            override fun apply(value: Long) = value + operand
            override fun apply(values: LongRange) = values + operand
        }

        data class SubtractFrom(val operand: Long) : Operation {
            override fun apply(value: Long) = operand - value
            override fun apply(values: LongRange) = (operand - values.last)..(operand - values.first)
        }
    }

    private enum class Comparison { LT, GT }

    private data class Condition(val comparison: Comparison, val threshold: Long) {
        val whereTrue: LongRange = when (comparison) {
            Comparison.LT -> Long.MIN_VALUE..(threshold - 1)
            Comparison.GT -> (threshold + 1)..Long.MAX_VALUE
        }

        val whereFalse: LongRange = when (comparison) {
            Comparison.LT -> threshold..Long.MAX_VALUE
            Comparison.GT -> Long.MIN_VALUE..threshold
        }

        fun test(value: Long) = value in whereTrue
    }

    private data class Instruction(val operation: Operation, val condition: Condition?) {
        companion object {
            private val PATTERN = Regex("""acc = (acc|-?\d+) [+-] (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""")

            fun parse(line: String): Instruction {
                val (left, right, comparison, threshold) = PATTERN.matchEntire(line)?.destructured ?: error("Unparsable input: $line")
                val operation = if (left == "acc") Operation.Add(right.toLong()) else Operation.SubtractFrom(left.toLong())
                val condition = comparison.takeIf { it.isNotEmpty() }?.let {
                    Condition(if (it == "<") Comparison.LT else Comparison.GT, threshold.toLong())
                }

                return Instruction(operation, condition)
            }
        }

        fun apply(value: Long): Long = if (condition?.test(value) == false) value else operation.apply(value)

        fun apply(reachable: ReachableValues): List<ReachableValues> = buildList {
            val (values, inputCount) = reachable

            if (condition == null) {
                add(ReachableValues(operation.apply(values), inputCount))
            } else {
                (values overlap condition.whereFalse)?.let { add(ReachableValues(it, inputCount)) }
                (values overlap condition.whereTrue)?.let { add(ReachableValues(operation.apply(it), inputCount)) }
            }
        }
    }
}
