package year2026

import utils.Parser
import utils.Solution

fun main() {
  Day2.run()
}

typealias Day2In = String

private val waypoints = "roygbv".repeat(2)

object Day2 : Solution<Day2In>() {
  override val name = "day2"
  override val parser: Parser<Day2In> = Parser { it.trim() }

  private fun programDist(program: String): Int {
    return program.fold(0 to 'r') { (acc, pos), next ->
      val pos = waypoints.indexOf(pos)
      val nextPos = waypoints.indexOf(next, startIndex = pos + 1)
      (acc + nextPos - pos) to next
    }.first
  }

  override fun part1(): Int {
    return programDist(input)
  }

  override fun part2(): Int {
    val sortOrder = waypoints.drop(1).take(6).reversed()
    val sortedInput = input.toCharArray().sortedBy { sortOrder.indexOf(it) }.joinToString("")
    return programDist(sortedInput)
  }
}
