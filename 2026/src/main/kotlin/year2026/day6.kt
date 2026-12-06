package year2026

import utils.Graph
import utils.Parser
import utils.Solution
import utils.Vec2i
import utils.cut
import utils.mapItems
import kotlin.collections.forEach

fun main() {
  Day6.run(skipTest = true)
}

typealias Day6In = List<Day6.Light>

object Day6 : Solution<Day6In>() {
  override val name = "day6"
  override val parser: Parser<Day6In> = Parser.lines.mapItems { str ->
    val (idStr, edgesStr) = str.cut("-")
    val edges = edgesStr.split(",").map { it.toInt() }
    Light(idStr.toInt(), edges)
  }

  data class Light(
    val id: Int,
    val edges: List<Int>,
  )

  fun graphAndCorners(): Pair<Graph<Int, Unit>, List<Int>> {
    // create a complete id -> edges adjacency map
    val adj = mutableMapOf<Int, Set<Int>>()
    input.forEach { e ->
      adj[e.id] = (adj[e.id] ?: emptySet()) + e.edges.toSet()
      e.edges.forEach { id ->
        adj[id] = (adj[id] ?: emptySet()) + setOf(e.id)
      }
    }

    val corners = adj.entries.filter { (_, v) -> v.size == 2 }.map { it.key }

    val g = Graph(
      edgeFn = { id -> adj[id]?.map { Unit to it } ?: emptyList() },
      nodes = adj.keys,
    )

    return g to corners
  }

  override fun part1(): Any? {
    val (g, corners) = graphAndCorners()
    return g.nodes!!.first { cell ->
      val d = g.shortestPath(cell, corners[0]).first
      corners.drop(1).all { corner ->
        g.shortestPath(cell, corner).first == d
      }
    }
  }

  override fun part2(): String {
    val (g, corners) = graphAndCorners()

    val w = minOf(
      g.shortestPath(corners[0], corners[1]).first,
      g.shortestPath(corners[0], corners[2]).first,
    )

    val fixed = if (w == 2) {
      // test
      mapOf(
        1 to Vec2i(11, 20),
        2 to Vec2i(10, 22),
        3 to Vec2i(12, 20),
      )
    } else {
      // puzzle
      mapOf(
        1 to Vec2i(47, 30),
        2 to Vec2i(29, 59),
        3 to Vec2i(56, 35),
      )
    }

    // find tl,tr candidates from p1
    val pt = fixed[1]!!

    val cornerDists = corners.map { g.shortestPath(1, it).first }
    val cornerDistsSorted = cornerDists.sorted()

    // find all possible top-left coord variants
    val variants = (fixed.maxOf { (_, p) -> p.x - w } .. fixed.minOf { (_, p) -> p.x }).flatMap { x0 ->
      (fixed.maxOf { (_, p) -> p.y - w } .. fixed.minOf { (_, p) -> p.y }).filter { y0 ->
        val dists = listOf(
          (pt.x - x0) + (pt.y - y0), // tl
          (x0 + w - pt.x) + (pt.y - y0), // tr
          (x0 + w - pt.x) + (y0 + w - pt.y), // br
          (pt.x - x0) + (y0 + w - pt.y), // bl
        ).sorted()

        dists.withIndex().all { (idx, i) -> i == cornerDistsSorted[idx] }
      }.map { Vec2i(x0, it) }
    }

    require(variants.size == 1) {
      "More than one candidate for top-left: $variants"
    }
    val tl = variants.first()
    val tr = tl + Vec2i(w, 0)

    // map tl,tr to corner ids
    fun findCornerId(corner: Vec2i): Int {
      val ids = fixed.map { (id, p) ->
        val toCorners = corners.map { g.shortestPath(id, it).first }
        val tlDist = p.manhattanDistanceTo(corner)
        toCorners.withIndex().filter { (_, d) -> d == tlDist }.map { (idx, _) -> corners[idx] }.toSet()
      }
      return ids.reduce { a, b -> a intersect b }.apply { require(size == 1) }.first()
    }
    val tlId = findCornerId(tl)
    val trId = findCornerId(tr)

    // solve the equation, knowing tlId, trId and tl coords
    val find = if (w == 2) 7 else 2026
    val d1 = g.shortestPath(find, tlId).first
    val d2 = g.shortestPath(find, trId).first

    // eq1:
    // x - tl.x + y - tl.y = d1
    // x + y = d1 + tl.x + tl.y

    // eq2:
    // tl.x + w - x + y - tl.y = d2
    // y - x = d2 - tl.x - w + tl.y
    // y = d2 - tl.x - w + tl.y + x

    // sub eq2 into eq1:
    // x + (d2 - tl.x - w + tl.y + x) = d1 + tl.x + tl.y
    // 2*x = d1 + tl.x + tl.y - d2 + tl.x + w - tl.y
    // x = (d1 + 2*tl.x - d2 + w) / 2
    val x = (d1 + 2 * tl.x - d2 + w) / 2
    val y = d1 + tl.x + tl.y - x
    return "$x,$y"
  }
}
