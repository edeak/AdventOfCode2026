package endredeak.aoc2026

fun main() {
    solve("Fulminating Farmland") {
        val input = lines.first().toCharArray()

        val letters = input.groupBy { it }.mapValues { it.value.count() }.toMutableMap()
        val map = "roygbv".mapIndexed { i, c -> c to i }.toMap()
        val len = map.size

        fun dist(c: Char, n: Char): Int = (map[n]!! - map[c]!! + len).mod(len).let { if (it == 0) 6 else it }
        part1("3384") {
            input
                .toMutableList()
                .apply { addFirst('r') }
                .windowed(2)
                .sumOf { (c, n) -> dist(c, n)}
        }

        part2("5587") {
            var c = 'r'
            var res = 0
            do {
                letters
                    .filter { it.value > 0 }
                    .keys
                    .map { n -> n to dist(c, n) }
                    .maxBy { it.second }
                    .let { (k, v) ->
                        res += v
                        letters[k] = letters[k]!! - 1
                        c = k
                    }
            } while(letters.any { it.value > 0})
            res
        }
    }
}