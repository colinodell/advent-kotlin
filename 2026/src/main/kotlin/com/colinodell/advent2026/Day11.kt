package com.colinodell.advent2026

class Day11(val input: List<String>) {
    private val instructions = input.map(Instruction::parse)

    fun solvePart1() = instructions.fold(2026L) { acc, i -> i.apply(acc) }

    private enum class Op { ADD, SUB_FROM }
    private enum class Cmp { LT, GT }

    private data class Condition(val cmp: Cmp, val y: Long) {
        fun test(a: Long) = when (cmp) {
            Cmp.LT -> a < y
            Cmp.GT -> a > y
        }
    }

    private data class Instruction(val op: Op, val x: Long, val cond: Condition?) {
        companion object {
            fun parse(input: String): Instruction {
                val matches = Regex("""acc = (acc|-?\d+) [+-] (acc|-?\d+)(?: if acc ([<>]) (-?\d+))?""").matchEntire(input)?.groupValues ?: throw IllegalArgumentException("Unparsable input: $input")
                var cond: Condition? = null

                if (matches[3] != "") {
                    cond = Condition(if (matches[3] == "<") Cmp.LT else Cmp.GT, matches[4].toLong())
                }

                return if (matches[1] == "acc") {
                    Instruction(Op.ADD, matches[2].toLong(), cond)
                } else {
                    Instruction(Op.SUB_FROM, matches[1].toLong(), cond)
                }
            }
        }

        fun apply(a: Long): Long {
            if (cond != null && !cond.test(a)) {
                return a
            }

            return if (op == Op.ADD) a + x else x - a
        }
    }
}
