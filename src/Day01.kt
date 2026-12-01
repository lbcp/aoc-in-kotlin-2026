fun main() {
    fun solve(input: List<String>, part1: Boolean = true): Int {
        val counts = mutableMapOf<Int, Int>()
        for (i in input.distinct()) counts[i.toInt()] = input.count { it == i }

        var result = 1
        repeat(3) {
            val maxVal = if (part1) counts.maxBy { it.value } else counts.minBy { it.value }
            result *= maxVal.key
            counts.remove(maxVal.key)
        }
        return result
    }

    val testInput = readInput("Day01_Test")
    check(solve(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    solve(input).println()

    check(solve(testInput, false) == 193050)
    solve(input, part1 = false).println()

}
