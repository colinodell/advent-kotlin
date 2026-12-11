package com.colinodell.advent

import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

fun Int.clamp(
    min: Int,
    max: Int,
) = maxOf(min, minOf(max, this))

fun Long.clamp(
    min: Long,
    max: Long,
) = maxOf(min, minOf(max, this))

fun Double.clamp(
    min: Double,
    max: Double,
) = maxOf(min, minOf(max, this))

fun Int.pow(n: Int) = toDouble().pow(n).toInt()

fun Int.sqrt() = toDouble().pow(0.5).toInt()

fun Int.safeMod(other: Int) = ((this % other) + other) % other

fun Long.gcd(other: Long): Long {
    var a = this
    var b = other
    while (b != 0L) {
        val temp = b
        b = a % b
        a = temp
    }
    return a
}

fun Long.lcm(other: Long) = (this * other) / gcd(other)

fun Collection<Long>.lcm(): Long = when (this.size) {
    1 -> this.first()
    2 -> this.first().lcm(this.last())
    else -> this.first().lcm(this.drop(1).lcm())
}

fun <T> T?.default(default: T) = this ?: default

fun <T> Iterable<T>.firstOr(default: T) = firstOrNull() ?: default

fun <T> Iterable<T>.chunkedBy(separator: (T) -> Boolean): List<List<T>> = fold(mutableListOf(mutableListOf<T>())) { acc, t ->
    if (separator(t)) {
        acc.add(mutableListOf())
    } else {
        acc.last().add(t)
    }
    acc
}

/**
 * Counts through the first matching element.
 */
fun <T> Sequence<T>.countUntil(predicate: (T) -> Boolean): Int {
    var count = 0
    for (t in this@countUntil) {
        count++
        if (predicate(t)) {
            break
        }
    }
    return count
}

fun <T> Sequence<T>.firstUnchanged(): T = zipWithNext().firstNotNullOf { (previous, current) -> previous.takeIf { it == current } }

@OptIn(kotlin.experimental.ExperimentalTypeInference::class)
@OverloadResolutionByLambdaReturnType
@JvmName("productOfInt")
inline fun <T> Iterable<T>.productOf(selector: (T) -> Int): Int = fold(1) { acc, t -> acc * selector(t) }

@OptIn(kotlin.experimental.ExperimentalTypeInference::class)
@OverloadResolutionByLambdaReturnType
@JvmName("productOfLong")
inline fun <T> Iterable<T>.productOf(selector: (T) -> Long): Long = fold(1L) { acc, t -> acc * selector(t) }

@JvmName("productInt")
fun Iterable<Int>.product(): Int = productOf { it }

@JvmName("productLong")
fun Iterable<Long>.product(): Long = productOf { it }

fun <T : Comparable<T>> Iterable<T>.compareTo(other: Iterable<T>): Int {
    val otherI = other.iterator()
    for (e in this) {
        if (!otherI.hasNext()) {
            // other has run out of elements, so `this` is larger
            return 1
        }

        val c = e.compareTo(otherI.next())
        if (c != 0) {
            // found a position with a difference
            return c
        }
    }

    if (otherI.hasNext()) {
        // `this` has run out of elements, but other has some more, so other is larger
        return -1
    }

    // they're the same
    return 0
}

fun <T> List<T>.asRepeatedSequence() = generateSequence(0) { (it + 1) % this.size }.map(::get)

fun <T> List<List<T>>.transpose(): List<List<T>> {
    val columnCount = this.maxOfOrNull { it.size } ?: 0
    return List(columnCount) { colIndex ->
        this.mapNotNull { it.getOrNull(colIndex) }
    }
}

/**
 * All unordered pairs of distinct elements: [a, b, c] -> [(a, b), (a, c), (b, c)].
 */
fun <T> Collection<T>.permutationPairs() = buildList {
    val list = this@permutationPairs as? List<T> ?: this@permutationPairs.toList()
    for (i in list.indices) {
        for (j in i + 1 until list.size) {
            add(list[i] to list[j])
        }
    }
}

/**
 * Every ordering of the elements: [a, b] -> [[a, b], [b, a]].
 */
fun <T> Collection<T>.permutations(): List<Collection<T>> {
    if (size == 1) {
        return listOf(this)
    }

    return flatMap { e -> (this - e).permutations().map { listOf(e) + it } }
}

val IntRange.size get() = endInclusive - start + 1

val LongRange.size get() = endInclusive - start + 1

operator fun LongRange.plus(offset: Long): LongRange = (first + offset)..(last + offset)

infix fun LongRange.overlap(other: LongRange): LongRange? = (maxOf(first, other.first)..minOf(last, other.last)).takeUnless { it.isEmpty() }

/**
 * Returns a new list with the ranges condensed into the smallest possible set of ranges.
 *
 * For example, given the ranges [4..6, 1..3, 7..9], this will return [1..9].
 */
@JvmName("simplifyIntRanges")
fun Iterable<IntRange>.simplify(): List<IntRange> = sortedBy { it.first }.fold(mutableListOf()) { ranges, current ->
    when {
        ranges.isNotEmpty() && ranges.last().last >= current.first -> {
            val last = ranges.last()
            ranges[ranges.lastIndex] = last.first..max(last.last, current.last)
            ranges
        }
        else -> ranges.apply { add(current) }
    }
}

/**
 * Returns a new list with the ranges condensed into the smallest possible set of ranges.
 *
 * For example, given the ranges [4..6, 1..3, 7..9], this will return [1..9].
 */
@JvmName("simplifyLongRanges")
fun Iterable<LongRange>.simplify(): List<LongRange> = sortedBy { it.first }.fold(mutableListOf()) { ranges, current ->
    when {
        ranges.isNotEmpty() && ranges.last().last >= current.first -> {
            val last = ranges.last()
            ranges[ranges.lastIndex] = last.first..max(last.last, current.last)
            ranges
        }
        else -> ranges.apply { add(current) }
    }
}

fun Iterable<IntRange>.intersect(range: IntRange): Collection<IntRange> = buildList {
    for (r in this@intersect) {
        if (r.first >= range.last || r.last <= range.first) {
            continue
        } else {
            add(max(r.first, range.first)..min(r.last, range.last))
        }
    }
}

fun Iterable<IntRange>.subtract(range: IntRange): Collection<IntRange> = buildList {
    for (r in this@subtract) {
        if (r.first > range.last || r.last < range.first) {
            add(r)
        } else {
            if (r.first < range.first) {
                add(r.first until range.first)
            }
            if (r.last > range.last) {
                add(range.last + 1 until r.last + 1)
            }
        }
    }
}

/**
 * Returns a new list with the ranges clamped to the given min and max values.
 *
 * Any ranges that are completely outside the min/max range will be excluded.
 */
fun Iterable<IntRange>.clamp(
    min: Int,
    max: Int,
) = filter { it.first <= max && it.last >= min }
    .map { it.first.coerceAtLeast(min)..it.last.coerceAtMost(max) }

fun <T> Sequence<Pair<T, T>>.includingReversePairs(): Sequence<Pair<T, T>> = sequence {
    forEach {
        yield(Pair(it.first, it.second))
        yield(Pair(it.second, it.first))
    }
}

fun <T> Iterable<Pair<T, T>>.includingReversePairs() = asSequence().includingReversePairs()

fun <T, R> T?.ifNotNull(block: (T) -> R) {
    if (this != null) {
        block(this)
    }
}

fun <T, R> Iterable<T>?.mapIfNotNull(block: (T) -> R): List<R> {
    if (this == null) {
        return emptyList()
    }
    return map(block)
}

suspend fun <T : Any> SequenceScope<T>.yieldIfNotNull(t: T?) = if (t != null) yield(t) else Unit

fun String.containsInt() = toIntOrNull() != null

fun String.replaceAt(
    index: Int,
    char: Char,
) = this.substring(0, index) + char + this.substring(index + 1)

fun String.replaceAt(
    index: Int,
    length: Int,
    replacement: String,
) = this.substring(0, index) + replacement + this.substring(index + length)
