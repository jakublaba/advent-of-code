package dev.jakublaba.aoc2026

import dev.jakublaba.aoc2026.Day2Helpers.Color
import dev.jakublaba.getInput

fun main() {
    // input
    val input = getInput(day = 2)
        .reader()
        .readText()

    val program = input.trim()
        .toCharArray()
        .map(Color::from)

    // part 1
    val res1 = program
        // current state -> current color + total distance traveled
        // need to keep previous color in fold state to calculate the next distance
        .fold(Color.RED to 0) { (currColor, totalDist), nextColor ->
            nextColor to totalDist + currColor.distance(nextColor)
        }
        .second
    println("PART 1: $res1")

    // part 2
    // we don't care about order anymore, just a bag of instructions (colors) to take greedily from
    val instructions = program
        .groupingBy { it }
        .eachCount()
        .toMutableMap()

    var currentColor = Color.RED
    var totalDist = 0

    repeat(program.size) {
        // find color which will yield the max possible distance
        val nextColor = Day2Helpers.Color.entries
            .filter { instructions.getOrDefault(it, 0) > 0 }
            .maxBy { currentColor }

        // consume the instruction
        instructions[nextColor] = instructions.getOrDefault(nextColor, 0) - 1

        // self-explanatory
        totalDist += currentColor.distance(nextColor)
        currentColor = nextColor
    }

    val res2 = totalDist
    println("PART 2: $res2")
}

private fun Color.distance(other: Color): Int {
    val colors = Color.entries
    val distance = (colors.indexOf(other) - colors.indexOf(this) + colors.size) % colors.size

    return if (distance == 0) colors.size else distance
}

private object Day2Helpers {
    enum class Color(val code: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        companion object {
            fun from(code: Char) = entries.first { it.code == code }
        }
    }
}

