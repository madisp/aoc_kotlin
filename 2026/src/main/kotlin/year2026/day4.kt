package year2026

import utils.Parser
import utils.Solution
import utils.product

fun main() {
  Day4.run()
}

typealias Day4In = List<String>

object Day4 : Solution<Day4In>() {
  override val name = "day4"
  override val parser: Parser<Day4In> = Parser.lines

  fun solve(str: String): Int {
    return (1 until str.length).firstOrNull { len ->
      str.chunked(len).product().all { (a, b) ->
        (0 until minOf(a.length, b.length)).all {
          a[it] == '?' || b[it] == '?' || a[it] == b[it]
        }
      }
    } ?: str.length
  }

  override fun part1() = input.sumOf { solve(it) }
  override fun part2() = solve(input.joinToString(""))
}
