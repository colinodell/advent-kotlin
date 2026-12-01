package com.colinodell.advent

import java.io.File
import java.net.URI

// Originally adapted from Todd Ginsberg's Resources.kt (Copyright (c) 2021 by Todd Ginsberg)
object Inputs {
    fun inputAsText(fileName: String): String = File(fileName.toURI()).readText().trimEnd('\n')

    fun inputAsString(
        fileName: String,
        delimiter: String = "",
    ): String = inputAsListOfString(fileName).reduce { a, b -> "$a$delimiter$b" }

    fun inputAsListOfString(fileName: String): List<String> = File(fileName.toURI()).readLines()

    fun inputAsListOfInt(fileName: String): List<Int> = inputAsListOfString(fileName).map { it.toInt() }

    fun inputAsListOfLong(fileName: String): List<Long> = inputAsListOfString(fileName).map { it.toLong() }

    private fun String.toURI(): URI = Inputs.javaClass.classLoader.getResource(this)?.toURI()
        ?: throw IllegalArgumentException("Cannot find Resource: $this")
}
