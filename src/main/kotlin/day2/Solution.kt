package day2

import println
import readAsString

fun main() {
    check(part1("obbvb") == 16)
    check(part1("roygbv") == 11)
    check(part1("vbgyor") == 30)
    check(part1("vvvvvv") == 35)
    val puzzleInput = readAsString("day2/problem")
    part1(puzzleInput).println()

    check(part2("rybryb") == 32)
    check(part2("vrvbvg") == 33)
    check(part2("groovyyoyo") == 55)
    check(part2("roygbvroygbvroygbv") == 103)

    part2(puzzleInput).println()
}

fun part1(program: String): Int {
    val waypoints = "roygbv"

    var pos = 0
    var distance = 0

    program.forEach { next ->
        val newPos = waypoints.indexOf(next)

        distance += shift(newPos, pos, waypoints)
        pos = newPos
    }

    return distance
}

fun part2(input: String): Int {
    val program = input.toMutableList()
    val waypoints = "roygbv"

    var pos = 0
    var distance = 0

    while (program.isNotEmpty()) {
        // choose the letter that creates the biggest shift
        val orderedWaypoints = waypoints.drop(pos) + waypoints.take(pos + 1)

        val nextLetter = orderedWaypoints.last { it in program }

        val newPos = waypoints.indexOf(nextLetter)

        distance += shift(newPos, pos, waypoints)
        pos = newPos
        program.remove(nextLetter)
    }

    return distance
}

private fun shift(newPos: Int, pos: Int, waypoints: String): Int {
    val shift = (newPos - pos).mod(waypoints.length)
    return if (shift == 0) waypoints.length else shift
}
