package dev.jakublaba.aoc2026

import dev.jakublaba.getInput

fun main() {
    // input
    val grid = getInput(day = 3)
        .bufferedReader()
        .readLines()

    // part 1
    // transform input into a sparse matrix of sorts
    // store just tree positions in each row rather than full rows
    val treePositions = grid.mapIndexed { _, row ->
        row.mapIndexedNotNull { x, cell ->
            if (cell == '#') x else null
        }
    }

    // a top edge ultimately decides square's whole position
    // all we need to do is enumerate all potential top edges - every tree pair combination in each row
    // with that, we can just verify whether the 2 remaining points exist to count the square
    var nSquares = 0
    for (topRow in grid.indices) {
        val trees = treePositions[topRow]
        for (i in trees.indices) {
            for (j in i + 1 until trees.size) {
                val left = trees[i]
                val right = trees[j]
                val sideLen = right - left
                val bottomRow = topRow + sideLen

                if (bottomRow >= grid.size) continue

                if (grid[bottomRow][left] == '#' && grid[bottomRow][right] == '#') {
                    nSquares++
                }
            }
        }
    }

    val res1 = nSquares
    println("PART 1: $res1")

    // part 2
    val trees = grid.flatMapIndexed { y, line ->
        line.mapIndexedNotNull { x, cell ->
            if (cell == '#') Point(x, y) else null
        }
    }

    fun isTree(x: Int, y: Int) =
        y in grid.indices &&
                x in grid[y].indices &&
                grid[y][x] == '#'

    // the logic is similar to part 1
    // except now a square is determined by a diagonal rather than an edge
    // tree coordinates are a flat collection of points now because we need to consider every single pair
    // as a potential diagonal; other than that it's just mundane geometric calculations
    nSquares = 0
    for (i in trees.indices) {
        for (j in i + 1 until trees.size) {
            val first = trees[i]
            val second = trees[j]

            val dx = second.x - first.x
            val dy = second.y - first.y

            // discard diagonals with negative slope
            // could just as well discard the positive ones
            // just matters that we discard one of them so we don't count squares twice
            // important catch - don't discard all perfectly horizontal/vertical by accident
            if (dx < 0 || dy <= 0) continue

            val xSum = first.x + second.x
            val ySum = first.y + second.y

            // skip non-integer coordinates
            if ((xSum + dy) % 2 != 0 || (ySum + dx) % 2 != 0) continue
            // we don't check xSum-dy or ySum-dx here because it's redundant
            // if x+y is even, then x-y is as well and vice versa

            // remaining coords
            val x3 = (xSum - dy) / 2
            val y3 = (ySum + dx) / 2
            val x4 = (xSum + dy) / 2
            val y4 = (ySum - dx) / 2

            if (isTree(x3, y3) && isTree(x4, y4)) nSquares++
        }
    }

    val res2 = nSquares
    println("PART 2: $res2")
}

data class Point(val x: Int, val y: Int)
