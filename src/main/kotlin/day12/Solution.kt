package day12

import println
import readAsLines

fun main() {
    val testInput = readAsLines("day12/test")
    check(part1(testInput) == 0)

    val puzzleInput = readAsLines("day12/problem")
    part1(puzzleInput).println()

    check(part2(testInput) == 0)
    part2(puzzleInput).println()
}

fun part1(input: List<String>): Int {
    return 0
}

fun part2(input: List<String>): Int {
    return 0
}
