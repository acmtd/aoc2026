package day9

import println
import readAsLines

fun main() {
    val testInput = readAsLines("day9/test")
    check(part1(testInput) == 0)

    val puzzleInput = readAsLines("day9/problem")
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
