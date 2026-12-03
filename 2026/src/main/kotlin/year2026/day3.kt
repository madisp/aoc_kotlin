package year2026

import utils.Grid
import utils.Parser
import utils.Solution
import utils.Vec2i
import utils.withOobBehaviour

fun main() {
  Day3.run(skipPuzzle = false)
}

typealias Day3In = Grid<Char>

object Day3 : Solution<Day3In>() {
  override val name = "day3"
  override val parser: Parser<Day3In> = Parser.charGrid.map { it.withOobBehaviour(Grid.OobBehaviour.Default('.')) }

  private fun solve(rotates: Boolean = false): Int {
    return input.coords.filter { input[it] == '#' }.sumOf { first ->
      (first.x + 1 until input.width).sumOf { sx ->
        (first.y until input.height).count { sy ->
          val second = Vec2i(sx, sy)
          val edge = second - first
          input[second] == '#' &&
            (rotates || edge.x == 0 || edge.y == 0) &&
            input[second + edge.rotateCw()] == '#' &&
            input[second + edge.rotateCw() + edge.rotateCw().rotateCw()] == '#'
        }
      }
    }
  }

  override fun part1() = solve(rotates = false)
  override fun part2() = solve(rotates = true)
}
