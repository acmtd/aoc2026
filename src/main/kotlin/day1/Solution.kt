package day1

import println
import readAsLines

fun main() {
    val testInput = readAsLines("day1/test")
    check(part1(testInput) == 186276)

    val puzzleInput = readAsLines("day1/problem")
    part1(puzzleInput).println()

    check(part2(testInput) == 193050)
    part2(puzzleInput).println()
}

fun part1(input: List<String>): Int {
    val numbers = input.map { it.toInt() }

    val frequencies = numbers.groupingBy { it }.eachCount()

    val topThree = frequencies.entries.sortedByDescending { it.value }.associate { it.toPair() }.keys.take(3)

    return topThree.reduce { acc, i -> acc * i }
}

fun part2(input: List<String>): Int {
    val numbers = input.map { it.toInt() }

    val frequencies = numbers.groupingBy { it }.eachCount()

    val bottomThree = frequencies.entries.sortedBy { it.value }.associate { it.toPair() }.keys.take(3)

    return bottomThree.reduce { acc, i -> acc * i }
}
