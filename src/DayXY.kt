import kotlin.time.measureTime

fun main() {
    fun part1(input: List<String>): Int {
        val endResult = 1

        return endResult
    }

    fun part2(input: List<String>): Int {
        val endResult = 2
        return endResult
    }

    val testInput = readInput("Day02_Test")
    check(part1(testInput) == 92)

    // Read the input from the `src/Input/DayXY.txt` file.
    val input = readInput("Day02")
    val timePart1 = measureTime { part1(input).println() }
    println("Part 1 took $timePart1.")

    val testInput2 = readInput("Day02_Test2")
    check(part2(testInput2) == 223)

    repeat(20) {
        val timePart2 = measureTime { part2(input).println() }
        println("Part 2 took $timePart2.")
    }

}
