import kotlin.time.measureTime

fun main() {
    fun part1(input: List<String>): Int {
        val waypoints = mutableMapOf(   'r' to 0,
                                        'o' to 1,
                                        'y' to 2,
                                        'g' to 3,
                                        'b' to 4,
                                        'v' to 5)
        var endResult = 0

        input.forEach { line ->
            var result = 0
            var curPos = 'r'
            for (c in line) {
                var distance = waypoints[c]!! - waypoints[curPos]!!
                if (distance <= 0) distance += 6
                result += distance
                curPos = c
            }
            endResult += result
        }

        return endResult
    }

    fun part2(input: List<String>): Int {
        // There are two options here, I either precompute all distances and then check for max distance each time.
        // Or I calculate it every time. The first would probably be more efficient. The latter needs less code.
        // Thus, I go with the second approach.
        val waypoints = mutableMapOf(
            'r' to 0,
            'o' to 1,
            'y' to 2,
            'g' to 3,
            'b' to 4,
            'v' to 5)
        var endResult = 0

        input.forEach { line ->
            var result = 0
            var curPos = 'r'
            var program = line
            val highestDistance = 6
            while (program.isNotEmpty()) {
                var tempPos = curPos
                var maxDistance = Int.MIN_VALUE
                for (c in program) {
                    var distance = waypoints[c]!! - waypoints[curPos]!!
                    if (distance <= 0) distance += 6
                    if (distance > maxDistance) {
                        maxDistance = distance
                        tempPos = c
                    }
                    if (distance == highestDistance) break  // This little line halves the execution time...
                }
                program = program.replaceFirst(tempPos.toString(), "")
                curPos = tempPos
                result += maxDistance
            }
        endResult += result
        }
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
