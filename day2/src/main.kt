const val basicPattern = "roygbv"

fun main() {
    println("Part 1")
    println(part1("obbvb"))
    println(part1("roygbv"))
    println(part1("vbgyor"))
    println(part1("vvvvvv"))

    println()

    println("Part 2")
    println(part2("rybryb"))
    println(part2("vrvbvg"))
    println(part2("groovyyoyo"))
    println(part2("roygbvroygbvroygbv"))
}

fun part1(program: String): Int {
    val pattern = basicPattern.repeat(program.length)

    var distance = 0
    var programIndex = 0
    var i = 0
    while (true) {
        if (i != 0) {
            val target = program[programIndex]

            if (pattern[i] == target) {
                distance = i
                programIndex++
                if (programIndex == program.length) break
            }
        }
        i++
    }

    return distance
}

fun part2(initialProgram: String): Int {
    val pattern = basicPattern.repeat(initialProgram.length + 1)
    val program = initialProgram.toList().sortedByDescending {
        (basicPattern.indexOf(it) - 1).mod(basicPattern.length)
    }

    var distance: Int
    var programIndex = 0
    var i = 0
    while (true) {
        if (i != 0) {
            val target = program[programIndex]

            if (pattern[i] == target) {
                distance = i
                programIndex++
                if (programIndex == program.size) break
            }
        }
        i++
    }

    return distance
}
