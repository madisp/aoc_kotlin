package year2026

import utils.Parser
import utils.Solution
import utils.cut

fun main() {
  Day5.run(skipPuzzle = false)
}

typealias Day5In = List<Day5.Op>

object Day5 : Solution<Day5In>() {
  override val name = "day5"
  override val parser: Parser<Day5In> = Parser {
    it.trim().split(" ").map { s ->
      val buttonStr = s.removePrefix("[").removeSuffix("]")
      when {
        buttonStr == "oct" -> Op.Oct
        buttonStr == "bksp" -> Op.Bksp
        "->" in buttonStr -> {
          val (needle, with) = buttonStr.cut("->")
          Op.Replace(needle, with)
        }
        buttonStr.startsWith("/") -> Op.Div(buttonStr.substring(1))
        buttonStr.startsWith("*") -> Op.Mul(buttonStr.substring(1))
        else -> Op.Append(buttonStr)
      }
    }
  }

  sealed interface Op {
    fun apply(to: String): String

    data class Append(val value: String) : Op {
      override fun apply(to: String) = if (to == "0") value else to + value
    }

    data class Mul(val value: String) : Op {
      override fun apply(to: String) = (value.toLong() * to.toLong()).toString()
    }

    data class Div(val value: String) : Op {
      override fun apply(to: String) = (to.toLong() / value.toLong()).toString()
    }

    data class Replace(val needle: String, val with: String) : Op {
      override fun apply(to: String) = to.replace(needle, with)
    }
    
    object Oct : Op {
      override fun apply(to: String) = to.toLong().toString(8)
    }

    object Bksp : Op {
      override fun apply(to: String) = if (to.length > 1) to.dropLast(1) else "0"
    }
  }

  override fun part1(): Long {
    fun press(state: String, presses: Int): Set<String> {
      if (presses == 3) {
        return setOf(state)
      }
      return input.map {
        press(it.apply(state), presses + 1)
      }.reduce { acc, states -> acc + states }
    }
    return press("0", 0).sumOf { it.toLong() }
  }

  override fun part2(): Long {
    val seen = mutableSetOf<String>()

    fun press(state: String) {
      if (state in seen) {
        return
      }
      seen += state
      for (btn in input) {
        val new = btn.apply(state)
        if (new.length <= 4) {
          press(new)
        }
      }
    }

    press("0")

    return seen.sumOf { it.toLong() }
  }
}
