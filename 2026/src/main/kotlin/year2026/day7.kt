package year2026

import utils.Memo
import utils.Parse
import utils.Parser
import utils.Solution
import utils.Vec2i
import utils.cut
import utils.map
import utils.mapItems

fun main() {
  Day7.run(skipTest = true)
}

typealias Day7In = Map<String, Day7.Rule>

object Day7 : Solution<Day7In>() {
  override val name = "day7"
  override val parser: Parser<Day7In> = Parser.lines.mapItems { line ->
    when {
      "is at" in line -> parseAbsolute(line)
      "is between" in line -> parseBetween(line)
      else -> parseRelative(line)
    }
  }.map { rules ->
    rules.associateBy { it.id }
  }

  sealed interface Rule {
    val id: String
  }

  @Parse("{id} is at {pt}")
  data class Absolute(override val id: String, val pt: Vec2i) : Rule

  @Parse("{id} is {off} from {fromId}")
  data class Relative(override val id: String, val fromId: String, val off: Vec2i) : Rule

  @Parse("{id} is between {fromId} and {toId}")
  data class Between(override val id: String, val fromId: String, val toId: String) : Rule

  fun parseVec2i(s: String): Vec2i {
    val (x, y) = s.cut(",").map { it.toInt() }
    return Vec2i(x, y)
  }

  override fun part1(): String {
    val location = Memo { id ->
      when (val rule = input[id] ?: throw NoSuchElementException("No node $id?")) {
        is Absolute -> rule.pt
        is Between -> {
          val from = this(rule.fromId)
          val to = this(rule.toId)
          Vec2i((from.x + to.x) / 2, (from.y + to.y) / 2)
        }
        is Relative -> this(rule.fromId) + rule.off
      }
    }
    val shovel = location("SHOVEL")
    return "${shovel.x},${shovel.y}"
  }
}
