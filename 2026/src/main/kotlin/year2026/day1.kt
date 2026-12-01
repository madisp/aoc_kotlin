package year2026

import utils.Parser
import utils.Solution
import utils.withCounts

fun main() {
  Day1.run()
}

typealias Day1In = List<Int>

object Day1 : Solution<Day1In>() {
  override val name = "day1"
  override val parser: Parser<Day1In> = Parser.intLines

  private fun solve(): List<Int> {
    return input.withCounts().entries.sortedByDescending { it.value }.map { it.key }
  }

  override fun part1(input: Day1In): Int {
    return solve().take(3).reduce { a, b -> a * b }
  }

  override fun part2(input: Day1In): Int {
    return solve().takeLast(3).reduce { a, b -> a * b }
  }
}
