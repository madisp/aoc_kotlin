package year2026

import utils.Parser
import utils.Solution

fun main() {
  Day4.run()
}

typealias Day4In = List<String>

object Day4 : Solution<Day4In>() {
  override val name = "day4"
  override val parser: Parser<Day4In> = Parser.lines

  private fun combine(a: String, b: String): String? {
    val len = minOf(a.length, b.length)
    return buildString(len) {
      (0 until len).forEach {
        append(when {
          a[it] == '?' -> b[it]
          b[it] == '?' -> a[it]
          a[it] == b[it] -> a[it]
          else -> return@combine null
        })
      }
    }
  }

  fun solve(str: String): Int {
    return (1 until str.length).firstOrNull { len ->
      val template = str.substring(0, len)
      str.chunked(len).asSequence().drop(1).fold<String, String?>(template) { template, s ->
        template?.let { combine(it, s) }
      } != null
    } ?: str.length
  }

  override fun part1() = input.sumOf { solve(it) }
  override fun part2() = solve(input.joinToString(""))
}
