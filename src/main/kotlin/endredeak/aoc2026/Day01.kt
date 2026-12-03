package endredeak.aoc2026

import endredeak.aoc2026.lib.utils.product

fun main() {
    solve("Dusty Shed") {
        val input = lines.map { it.toLong()}

        fun List<Long>.calc(selector: List<Long>.(Int) -> List<Long>): Long =
            groupBy { it }
                .entries
                .sortedBy { it.value.size }
                .map { it.key}
                .selector(3)
                .product()

        part1(82169685) {
            input.calc(List<Long>::takeLast)
        }

        part2(201179790) { input.calc(List<Long>::take) }
    }
}