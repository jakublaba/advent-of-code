package dev.jakublaba.aoc2026

import dev.jakublaba.getInput

// self-explanatory, no need for description
fun main() {
    // input
    val ids = getInput(day = 1)
        .bufferedReader()
        .lineSequence()

    // part 1
    val idCounts = ids
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()

    val idsDescending = idCounts.entries
        .sortedByDescending { it.value }
        .map { it.key }


    val res1 = idsDescending
        .take(3)
        .reduce(Int::times)
    println("PART 1: $res1")

    // part 2
    val res2 = idsDescending
        .takeLast(3)
        .reduce(Int::times)
    println("PART 2: $res2")
}
