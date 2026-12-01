fun main() {
    /** put the input array here */
    val input = listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76)
    val countMap: MutableMap<Int, Int> = mutableMapOf()
    input.forEach {
        var count = countMap.getOrPut(it) { 0 }
        count++
        countMap[it] = count
    }
    val sorted = countMap.entries.sortedBy { it.value }.map { it.key }
    val result = sorted.takeLast(3).reduce(Int::times)
    val result2 = sorted.take(3).reduce(Int::times)
    println(result)
    println(result2)
}
