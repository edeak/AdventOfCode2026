package endredeak.aoc2026

import endredeak.aoc2026.lib.utils.Coord
import endredeak.aoc2026.lib.utils.toGrid

fun main() {
    solve("Foggy Forest") {
        val input = lines
            .toGrid { it }
            .filter { c -> c.value == '#' }
            .map { it.key }
            .toSet()

        fun Set<Coord>.square(c1: Coord, c2: Coord): Boolean =
            containsAll(
                setOf(
                    Coord(c1.x - (c2.y - c1.y), c1.y + (c2.x - c1.x)),
                    Coord(c2.x - (c2.y - c1.y), c2.y + (c2.x - c1.x))
                )
            )

        fun calc(filter: (Coord, Coord) -> Boolean) =
            input.sumOf { c1 ->
                input.count { c2 ->
                    c2.x < c1.x && filter(c2, c1) && input.square(c1, c2)
                }
            }

        part1(374) { calc { c2, c1 -> c2.y == c1.y } }

        part2(1920) { calc { c2, c1 -> c2.y <= c1.y } }
    }
}