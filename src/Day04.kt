import kotlin.time.measureTime

fun main() {
    fun findPatterns(sequence: String): Int {
        // Idea: A search window that checks repeated patterns.
        // Finding a question mark would count as found.
        val potentialMatches = mutableListOf<Int>()
        // A potential shortcut: Get the amount of unique chars.
        val uniqueChars = sequence.filterNot { it == '?' }.toCharArray().distinct()
        //println(sequence)
        //println(uniqueChars)
        //println("UniqueChars: ${uniqueChars.size}")
        if (uniqueChars.size <= 1) return 1
        // Trying a sliding window search
        windowLoop@ for (windowSize in uniqueChars.size until sequence.length) {
            val reps = sequence.length / (windowSize)
            //println("Sequence length: ${sequence.length}")
            //println("Repeats $reps")
            val window = sequence.slice(0..windowSize - 1)
            //println("Search window: $window")
            var searchWindow = window
            search@ for ((i, c) in searchWindow.withIndex()) {
                //println("Starting search: $c")
                for (rep in 1..reps) {
                    // to make it easier to read
                    val evalLetter = windowSize * rep + i
                    //println("Current Char: $c; CurrentSearchChar: ${searchWindow[i]}\tRepeating $rep;\tWindow size: $windowSize")
                    //println(sequence)
                    if (windowSize * rep + i >= sequence.length) continue
                    //println("Sequence: ${sequence[evalLetter]}")
                    if (searchWindow[i] == '?') {
                        // if (sequence[evalLetter] == '?') continue
                        searchWindow = buildString {
                            append(searchWindow.slice(0 until i))
                            append(sequence[evalLetter])
                            append(searchWindow.slice(i + 1 until windowSize))
                        }
                        //println("New Window: $searchWindow")
                    } // I think I have to modify it.
                    else if (searchWindow[i] == sequence[evalLetter] || sequence[evalLetter] == '?') continue
                    else if (searchWindow[i] != sequence[evalLetter]) continue@windowLoop
                }
            }
            println("Sequence was: $sequence")
            println("Search window: $searchWindow")
            return windowSize
        }
        println("Sequence failed: $sequence")
        //throw Exception("Unable to find a matching pattern for sequence.$sequence")
        return sequence.length
    }

    fun part1(input: List<String>): Int {
        var endResult = 0
        for (i in input) {
            val patLength = findPatterns(i)
            endResult += patLength
            println("For test input: $i")
            println("Pattern Length: $patLength")
        }
        return endResult
    }

    fun part2(input: List<String>): Int {
        val endResult = 2
        return endResult
    }

    val testInput = readInput("Day04_Test")
    println(testInput)
    check(part1(testInput) == 16)

    // Read the input from the `src/Input/DayXY.txt` file.
    val input = readInput("Day04")
    val timePart1 = measureTime { part1(input).println() }
    println("Part 1 took $timePart1.")
/*
        val testInput2 = readInput("Day02_Test2")
        check(part2(testInput2) == 223)

        repeat(20) {
            val timePart2 = measureTime { part2(input).println() }
            println("Part 2 took $timePart2.")
        }


         */
}
