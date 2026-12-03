import kotlin.time.measureTime

fun main() {
    fun testTreePos(input: List<String>, treeLocs:List<Pair<Int, Int>>): Boolean {
        for ((first, second) in treeLocs) {
            if (first in input.indices && second in input[0].indices) {
                if (input[first][second] != '#') return false
            } else return false
        }
        return true
    }

    fun getTrees(input: List<String>): List<Pair<Int, Int>> {
        val trees = mutableListOf<Pair<Int, Int>>()
        for ((rowNo, row) in input.withIndex()) {
            for ((colNo, col) in row.withIndex()) {
                if (col == '#') trees.add(Pair(rowNo, colNo))
            }
        }
        return trees.toList()
    }

    fun part1(input: List<String>): Int {
        // Idea: Make a map of Tree tiles. Then iterate over all downward squares from there.
        val foundSets = mutableSetOf<Set<Pair<Int, Int>>>()
        val trees = getTrees(input)

        for (dist in 1 until input.size) {
            for (tree in trees) {
                val treeLocations = listOf(
                    Pair(tree.first, tree.second + dist),
                    Pair(tree.first + dist, tree.second + dist),
                    Pair(tree.first + dist, tree.second))
                    if (testTreePos(input, treeLocations)) {
                        val treeSet = treeLocations.toMutableSet()
                        treeSet.add(tree)
                        foundSets.add(treeSet)
                    }
            }
        }

        return foundSets.size
    }

    fun part2(input: List<String>): Int {
        val foundSets = mutableSetOf<Set<Pair<Int, Int>>>()
        val trees = mutableListOf<Pair<Int, Int>>()
        for ((rowNo, row) in input.withIndex()) {
            for ((colNo, col) in row.withIndex()) {
                if (col == '#') trees.add(Pair(rowNo, colNo))
            }
        }
        for (dist in 1 until input.size) {
            for ((y, x) in trees) {
                for (rotation in 0 until input.size - 1) {
                    val treeLocations = listOf(
                        Pair(y + rotation, x + dist - rotation),
                        Pair(y + dist, x + dist - (rotation*2)),
                        Pair(y + dist - rotation , x - rotation)
                    )

                    if (testTreePos(input, treeLocations)) {
                        val treeSet = treeLocations.toMutableSet()
                        treeSet.add(Pair(y, x))
                        foundSets.add(treeSet)
                    }
                }
            }
        }
        return foundSets.size
    }

    val testResults = listOf(1, 2, 2, 5, 30)
    for (i in 1..5) {
        val testInput = readInput("Day3_Test$i")
        check(part1(testInput) == testResults[i-1])
    }

    // Read the input from the `src/Input/DayXY.txt` file.
    val input = readInput("Day03")
    val timePart1 = measureTime { part1(input).println() }
    println("Part 1 took $timePart1.")
    val testResults2 = listOf(1, 1, 1, 1, 6, 6, 5, 196)

    for (i in 6..13) {
        val testInput = readInput("Day3_Test$i")
        check(part2(testInput) == testResults2[i-6])
    }

    repeat(5) {
        val timePart2 = measureTime { part2(input).println() }
        println("Part 2 took $timePart2.")
    }



}
