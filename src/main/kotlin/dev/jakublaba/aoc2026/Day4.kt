package dev.jakublaba.aoc2026

import dev.jakublaba.aoc2026.Day4Helpers.Color
import dev.jakublaba.getInput

fun main() {
    // input
    val inputLines = getInput(day = 4)
        .reader()
        .readLines()

    // part 1
    val res1 = inputLines
        .map { it.map(Color::from) }
        .sumOf(::minimumInstructions)

    println("PART 1: $res1")

    // part 2
    val res2 = inputLines
        .flatMap { it.map(Color::from) }
        .toList()
        .let { minimumInstructions(it) }

    println("PART 2: $res2")
}

private fun minimumInstructions(barcode: List<Color>): Int {
    return (1..barcode.size).first { canProduce(barcode, it) }
}

/**
 * Check if barcode can be produced with the given instruction amount
 *
 * @param barcode Barcode to check
 * @param n Amount of instructions
 */
private fun canProduce(barcode: List<Color>, n: Int): Boolean {
    val instructions = Array(n) { Color.UNKNOWN }

    barcode.forEachIndexed { i, color ->
        if (color != Color.UNKNOWN) {
            val idx = i % n
            val assignedColor = instructions[idx]

            if (assignedColor != Color.UNKNOWN && assignedColor != color) {
                return false
            }

            instructions[idx] = color
        }
    }

    return true
}

private object Day4Helpers {
    enum class Color(val code: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v'),
        UNKNOWN('?');

        companion object {
            fun from(code: Char) = entries.first { it.code == code }
        }
    }
}
