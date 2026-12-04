package day3

import println
import readAsLines

fun main() {
    val testInputs = listOf(
        """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent(),
        """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent(),
        """
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent(),
        """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent(),
        """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent(),
        """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent(),
        """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent(),
        """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent(),
        """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent(),
        """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()
    )

    val testResults = listOf(1, 1, 1, 1, 2, 2, 2, 2, 5, 30)

    testInputs.forEachIndexed { index, input ->
        check(part1(input.lines()) == testResults[index])
    }

    val puzzleInput = readAsLines("day3/problem")
    part1(puzzleInput).println()

    val testInputsPart2 = listOf(
        """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent(),
        """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent(),
        """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent(),
        """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent(),
        """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent(),
        """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent(),
        """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent(),
        """
      #######
      #######
      #######
      #######
      #######
      #######
      #######
        """.trimIndent()
    )
    val testResultsPart2 = listOf(1, 1, 1, 1, 6, 6, 5, 196)

    testInputsPart2.forEachIndexed { index, input ->
        check(part2(input.lines()) == testResultsPart2[index])
    }

    part2(puzzleInput).println()
}

data class Point(val row: Int, val col: Int) {}

fun getTrees(rows: List<String>): List<Point> {
    return buildList {
        rows.forEachIndexed { rowNum, row ->
            row.forEachIndexed { colNum, ch ->
                if (ch == '#') {
                    add(Point(rowNum, colNum))
                }
            }
        }
    }
}

data class Square(val corners: Set<Point>) {}

fun part1(rows: List<String>): Int {
    val trees = getTrees(rows)
    val squares = mutableListOf<Square>()

    // to find a square, need to find three other corners:  same-x, same-y, and diagonal
    trees.forEach { c ->
        val sameRow = trees.filter { it.row == c.row && it.col != c.col }

        sameRow.forEach { sr ->
            // we need to know if two other points exist to make it a square
            val distance = sr.col - c.col
            val otherPoints = listOf(Point(c.row + distance, c.col), Point(c.row + distance, sr.col))

            if (trees.containsAll(otherPoints)) {
                squares.add(Square(setOf(c, sr, otherPoints[0], otherPoints[1])))
            }
        }
    }

    return squares.distinct().size // 394
}

fun otherPointsAllowingRotation(p1: Point, p2: Point): List<Point> {
    val dRow = p2.row - p1.row
    val dCol = p2.col - p1.col

    return listOf(Point(p1.row + dCol, p1.col - dRow), Point(p2.row + dCol, p2.col - dRow))
}

fun part2(rows: List<String>): Int {
    val trees = getTrees(rows)
    val squares = mutableListOf<Square>()

    // each tree needs to be compared to each other tree, to see if they have the needed other corners to make a square
    // to find a square, need to find three other corners:  same-x, same-y, and diagonal
    trees.forEach { t1 ->
        trees.forEach { t2 ->
            if (t1 == t2) return@forEach
            val otherPoints = otherPointsAllowingRotation(t1, t2)

            if (trees.containsAll(otherPoints)) {
                squares.add(Square(setOf(t1, t2, otherPoints[0], otherPoints[1])))
            }
        }
    }

    val result = squares.distinct().size
    println(result)
    return result
}