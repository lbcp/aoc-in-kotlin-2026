import kotlin.time.measureTime

fun main() {
    fun findPatterns(sequence: String): Int {
        val uniqueChars = sequence.filterNot { it == '?' }.toCharArray().distinct()
        if (uniqueChars.size <= 1) return 1
        // Trying a sliding window search
        windowLoop@ for (windowSize in uniqueChars.size until sequence.length) {
            val reps = sequence.length / (windowSize)
            val window = sequence.slice(0..<windowSize)
            var searchWindow = window
            for ((i, _) in searchWindow.withIndex()) {
                for (rep in 1..reps) {
                    val evalLetter = windowSize * rep + i

                    if (windowSize * rep + i >= sequence.length) continue
                    if (searchWindow[i] == '?') {
                        searchWindow = buildString {
                            append(searchWindow.slice(0 until i))
                            append(sequence[evalLetter])
                            append(searchWindow.slice(i + 1 until windowSize))
                        }
                    }
                    else if (searchWindow[i] == sequence[evalLetter] || sequence[evalLetter] == '?') continue
                    else if (searchWindow[i] != sequence[evalLetter]) continue@windowLoop
                }
            }
            return windowSize
        }
        return sequence.length
    }

    fun part1(input: List<String>): Int {
        var endResult = 0
        for (i in input) {
            val patLength = findPatterns(i)
            endResult += patLength
        }
        return endResult
    }

    fun part2(input: List<String>): Int {
        val newInput = input.joinToString("")
        val endResult = findPatterns(newInput)
        return endResult
    }

    val testInput = readInput("Day04_Test")
    check(part1(testInput) == 16)

    // Read the input from the `src/Input/DayXY.txt` file.
    val input = readInput("Day04")
    val timePart1 = measureTime { part1(input).println() }
    println("Part 1 took $timePart1.")
    val testInput2 = readInput("Day04_Testx")
    check(part2(testInput2) == 16)
    val timePart2 = measureTime { part2(input).println() }
    println("Part 2 took $timePart2.")

}
