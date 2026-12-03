package day2

import println
import readAsString
import kotlin.math.absoluteValue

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

fun part1(input: String): Int {
    val program = input.toCharArray()
    val waypoints = "roygbv".toCharArray()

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
    val program = input.toCharArray().toMutableList()
    val waypoints = "roygbv".toCharArray()

    var pos = 0
    var distance = 0

    var newProgram = mutableListOf<Char>()
    while (program.isNotEmpty()) {
        // choose the letter that creates the biggest shift
        val orderedWaypoints = (waypoints.drop(pos.mod(waypoints.size)) + waypoints.take(pos.mod(waypoints.size))).toMutableList()
        orderedWaypoints += orderedWaypoints.first()

        val nextLetter = orderedWaypoints.filter { it in program }.takeLast(1)[0]

        val newPos = waypoints.indexOf(nextLetter)

        distance += shift(newPos, pos, waypoints)
        pos = newPos
        program.remove(nextLetter)
        newProgram.add(nextLetter)
    }

    newProgram.println()

    return distance
}

private fun shift(newPos: Int, pos: Int, waypoints: CharArray): Int {
    var shift = (newPos - pos).mod(waypoints.size)
    if (shift == 0) shift = waypoints.size
    return shift.absoluteValue
}
